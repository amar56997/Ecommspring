package com.example.ecomm.Configuration;

import com.example.ecomm.gateway.api.FakeStoreCategoryApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.json.GsonBuilderUtils;

@Configuration
public class RetrofitConfig {

    @Bean
    public Retrofit retrofit(){
        return new Retrofit.builder()
                .baseUrl("https://fakestoreapi.in/api")
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }
    @Bean
    public FakeStoreCategoryApi fakeStoreCategoryApi (Retrofit retrofit){
        return.retrofit.create(FakestoreCategoryApi.class);

    }

}

