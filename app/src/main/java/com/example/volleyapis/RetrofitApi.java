package com.example.volleyapis;


import com.example.volleyapis.models.UserModel;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface RetrofitApi {

    @POST("users")
    Call<UserModel> createPost(@Body UserModel user);

}