package com.syedirfan.utils;
import java.io.*; import java.util.Properties;
public final class ConfigReader {
 private static final Properties P=new Properties();
 static { try(InputStream in=ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")){ P.load(in); } catch(IOException e){ throw new IllegalStateException(e);} }
 private ConfigReader(){}
 public static String get(String k){ return System.getProperty(k,P.getProperty(k)); }
}
