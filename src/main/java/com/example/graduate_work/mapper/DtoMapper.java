package com.example.graduate_work.mapper;

import com.example.graduate_work.DTO.request.RegisterDto;
import com.example.graduate_work.DTO.request.UserDto;
import com.example.graduate_work.DTO.response.AdResponse;
import com.example.graduate_work.DTO.response.CommentResponse;
import com.example.graduate_work.DTO.response.ExtendedAdResponse;
import com.example.graduate_work.DTO.response.UserResponse;
import com.example.graduate_work.model.Ad;
import com.example.graduate_work.model.Comment;
import com.example.graduate_work.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DtoMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "role", constant = "USER")
    @Mapping(target = "avatarPath", ignore = true)
    @Mapping(target = "ads", ignore = true)
    @Mapping(target = "comments", ignore = true)
    User toUserFromRegisterDto(RegisterDto dto);

    @Mapping(source = "id", target = "pk")
    @Mapping(source = "author.id", target = "author")
    @Mapping(source = "imagePath", target = "image")
    AdResponse toAdResponse(Ad ad);

    @Mapping(source = "id", target = "pk")
    @Mapping(source = "author.firstName", target = "authorFirstName")
    @Mapping(source = "author.lastName", target = "authorLastName")
    @Mapping(source = "author.login", target = "email")
    @Mapping(source = "imagePath", target = "image")
    @Mapping(source = "author.phone", target = "phone")
    ExtendedAdResponse toExtendedAdResponse(Ad ad);

    @Mapping(source = "id", target = "pk")
    @Mapping(source = "author.id", target = "author")
    @Mapping(source = "author.avatarPath", target = "authorImage")
    @Mapping(source = "author.firstName", target = "authorFirstName")
    @Mapping(target = "createdAt", expression = "java(comment.getCreatedAt() == null ? null : comment.getCreatedAt().toEpochMilli())")
    CommentResponse toCommentResponse(Comment comment);

    UserDto toUserDto(User user);

    @Mapping(source = "avatarPath", target = "image")
    UserResponse toUserResponse(User user);
}
