package com.practice.threads;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecuteServiceEx implements Callable<Integer>{
	
	private String word;

	public ExecuteServiceEx(String word) {
		super();
		this.word = word;
	}

	@Override
	public Integer call() throws Exception {
		// TODO Auto-generated method stub
		Thread.sleep(5000);
		return this.word.length();
	}
	
	public static void main(String args[]) throws InterruptedException, ExecutionException {
		ExecutorService es = Executors.newCachedThreadPool();
		System.out.println("started");
		Future<Integer> result = es.submit(new ExecuteServiceEx("ranjith"));
		System.out.println("Word Length: "+ result.get());
		es.shutdown();
		
	}
	

}
