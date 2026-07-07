package main;

import java.util.Scanner;

import dao.accountbookImp;
import dao.accountbookdao;
import single.Singletone;

public class MainClass {

	public static void main(String[] args) {
	   Scanner sc = new Scanner(System.in); 
	   
	   accountbookdao dao = new accountbookdaoImp();
	   Singletone single = Singletone.getInstance();
	   
	   fileproc.load();
	   
	   while(true)
	   
	   
	   

	}

}
