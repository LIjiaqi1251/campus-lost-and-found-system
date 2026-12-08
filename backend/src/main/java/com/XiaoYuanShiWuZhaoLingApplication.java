package com;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
@ServletComponentScan(value = "com.ServletContextListener")
@MapperScan(basePackages = {"com.dao"})
public class XiaoYuanShiWuZhaoLingApplication extends SpringBootServletInitializer{

	public static void main(String[] args) {
		SpringApplication.run(XiaoYuanShiWuZhaoLingApplication.class, args);
		try{
			String url = "http://localhost:8080/xiaoyuansiwuzhaoling/front/index.html";
			Runtime.getRuntime().exec( "rundll32 url.dll,FileProtocolHandler " + url);
		}catch (Exception e){
		}
	}
	
	@Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder applicationBuilder) {
        return applicationBuilder.sources(XiaoYuanShiWuZhaoLingApplication.class);
    }
}
