package com.lifecycle;

public class LifeCycle extends Thread {
	public void run() {
		try {
			Thread.sleep(2000);
			System.out.println("Thread is running");
		}catch(InterruptedException e) {
			e.printStackTrace();
			
		}
	}
	public static void main(String[] args) throws InterruptedException {
		LifeCycle lc=new LifeCycle();  //new state
		System.out.println("state:"+lc.getState());
		lc.start();
		System.out.println("state after start:"+lc.getState());
		Thread.sleep(1000);
		System.out.println("state during sleep:"+lc.getState());
		
		lc.join();
		System.out.println("state after completion:"+lc.getState());
		
	}

}
