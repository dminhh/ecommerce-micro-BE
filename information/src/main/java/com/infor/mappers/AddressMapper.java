package com.infor.mappers;

import com.infor.DTO.AddressDTO;
import com.infor.models.Address;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface AddressMapper {
    AddressMapper INSTANCE = Mappers.getMapper(AddressMapper.class);

    @Mapping(source = "aDTO.city_id", target = "city_id")
    @Mapping(source = "aDTO.district_id", target = "district_id")
    @Mapping(source = "aDTO.ward_id", target = "ward_id")
    @Mapping(source = "aDTO.street", target = "street")
    @Mapping(source = "aDTO.user_id", target = "user_id")
    @Mapping(source = "phone", target = "phone")
    Address addressInputToAddress(AddressDTO aDTO, String phone);
}
