package com.example.graduate_work.constant;

public final class ApiPath {
    public static final String PATH_USERS = "/users";
    public static final String PATH_USERS_ME = "/me";
    public static final String PATH_USERS_SET_PASSWORD = "/set_password";
    public static final String PATH_USERS_IMAGE = "/me/image";
    public static final String PATH_REGISTER = "/register";
    public static final String PATH_LOGIN = "/login";
    public static final String PATH_ADS = "/ads";
    public static final String PATH_ADS_ID = "/{id}";
    public static final String PATH_ADS_ME = "/me";
    public static final String PATH_ADS_IMAGE = "/{id}/image";
    public static final String PATH_ADS_COMMENTS = "/{adId}/comments";
    public static final String PATH_ADS_COMMENT_BY_IDS = "/{adId}/comments/{commentId}";
    public static final String PATH_IMAGES = "/images";

    private ApiPath() {
    }
}
