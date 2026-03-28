package ru.specialist;

import static java.lang.System.out;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class App {
//Лабораторная 1.6 Переделать ServerSocket в многопоточный вариант

	public static final int CONNECTIONS = 100;
	
	/**
	 * @param args
	 * @throws IOException
	 */
	public static void main(String[] args) throws IOException {
		Runnable task = () -> {
			try {
				Socket cs = new Socket("localhost", 1111);
				OutputStreamWriter writer = new OutputStreamWriter(cs.getOutputStream(), Charset.forName("UTF-8"));
				writer.write("test: "+String.valueOf(Thread.currentThread().threadId())+"\n");//добавляем id thread
				writer.flush();
				BufferedReader reader = new BufferedReader(
						new InputStreamReader(cs.getInputStream(), Charset.forName("UTF-8")));
				out.println(reader.readLine());
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}
		};
		
		
		ExecutorService p = Executors.newFixedThreadPool(CONNECTIONS);
		for(int i=0; i < CONNECTIONS; i++)
			p.submit(task);
		
		p.shutdown();


	}

}
