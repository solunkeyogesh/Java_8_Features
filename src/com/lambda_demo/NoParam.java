package com.lambda_demo;

@FunctionalInterface
public interface NoParam<T,R> {
	
	R print(T t);

}
