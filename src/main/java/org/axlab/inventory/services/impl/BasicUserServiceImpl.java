package org.axlab.inventory.services.impl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axlab.inventory.constans.CacheConstants;
import org.axlab.inventory.constans.ExceptionConstans;
import org.axlab.inventory.dtos.BasicUserDto;
import org.axlab.inventory.dtos.PageDto;
import org.axlab.inventory.dtos.criterias.GenericCriteria;
import org.axlab.inventory.exceptions.CustomerException;
import org.axlab.inventory.mappers.BasicUserMapper;
import org.axlab.inventory.models.BasicUser;
import org.axlab.inventory.repositories.BasicUserRepository;
import org.axlab.inventory.repositories.specifications.BasicUserSpecification;
import org.axlab.inventory.services.BasicUserService;
import org.axlab.inventory.utils.SpecificationUtils;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


@Service
@AllArgsConstructor
@Slf4j
public class BasicUserServiceImpl implements BasicUserService {

    private BasicUserRepository basicUserRepository;
    private BasicUserMapper basicUserMapper;
    private PasswordEncoder passwordEncoder;

    @Override
    @Cacheable(value = CacheConstants.BASIC_USER_CACHE, key = "{#username, 1}")
    public BasicUserDto findByUsername(String username) {
        log.info("Fetching user from database: {}", username);
        final BasicUser basicUser = basicUserRepository.findByUsername(username)
                .orElseThrow(() -> new CustomerException(ExceptionConstans.USER_NOT_FOUND));
        final BasicUserDto basicUserDto = basicUserMapper.entityToDyo(basicUser);
        return basicUserDto;
    }

    @Override
    public PageDto<BasicUserDto> getAllByCriteria(GenericCriteria criteria) {
        final PageRequest pageRequest = SpecificationUtils.getPageRequest(criteria);
        BasicUserSpecification specification = new BasicUserSpecification(criteria);
        final Page<BasicUser> basicUserPage = basicUserRepository.findAll(specification, pageRequest);

        final List<BasicUserDto> basicUserDtos = basicUserMapper.entitiesToDtos(basicUserPage.getContent());
        return new PageDto<>(basicUserDtos, basicUserPage.getTotalPages(), basicUserPage.getTotalElements());
    }

    @Override
    @CacheEvict(value = CacheConstants.BASIC_USER_CACHE, key = "#basicUserDto.getUsername()")
    public BasicUserDto save(BasicUserDto basicUserDto) {
        isSaveBasicUserRequestValid(basicUserDto);

        BasicUser basicUser = basicUserMapper.dtoToEntity(basicUserDto);
        basicUser.setId(UUID.randomUUID().toString());
        basicUser.setPassword(passwordEncoder.encode(basicUserDto.getPassword()));
        basicUser = basicUserRepository.save(basicUser);

        basicUserDto = basicUserMapper.entityToDyo(basicUser);
        return basicUserDto;
    }

    private void isSaveBasicUserRequestValid(BasicUserDto basicUserDto) {
        // Functional logic checks
        if (basicUserDto == null)
            throw new CustomerException(ExceptionConstans.REQUEST_DATA_INVALID);
        BasicUser alreadyExist = basicUserRepository.findByUsername(basicUserDto.getUsername())
                .orElse(null);

        if (alreadyExist != null)
            throw new CustomerException(ExceptionConstans.DATA_ALREADY_EXIST);
    }
}
