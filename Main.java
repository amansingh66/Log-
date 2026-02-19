package com.sdi;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
	static Logger logger =LogManager.getLogger(Main.class);
	public static void main(String args[]) {
		logger.info("This is info log");
		logger.error("This is error log");
		logger.warn("Fatal error");
		logger.fatal("Fatal");
	}
}
