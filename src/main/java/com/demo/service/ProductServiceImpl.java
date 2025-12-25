package com.demo.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.beans.Product;
import com.demo.dao.ProductDao;

@Service("pservice")
public class ProductServiceImpl implements ProductService{
   @Autowired
   private ProductDao pdao;

public void addProduct(Product p) {
	/*
	 * Scanner sc=new Scanner(System.in); System.out.println("enter id"); int
	 * pid=sc.nextInt(); System.out.println("enter name"); String nm=sc.next();
	 * System.out.println("enter qty"); int qty=sc.nextInt();
	 * System.out.println("enter price"); double pr=sc.nextDouble();
	 * System.out.println("enter date(dd-MM-yyyy)"); String dt=sc.next(); LocalDate
	 * ldt=LocalDate.parse(dt,DateTimeFormatter.ofPattern("dd-MM-yyyy")); Product
	 * p=new Product(pid,nm,qty,pr,ldt);
	 */
	pdao.save(p);




	
}

public List<Product> getAllProduct() {
	return pdao.findAll();
}

@Override
public Product getById(int id) {
	return pdao.findById(id);
}

@Override
public int updateProduct(Product p) {
	return pdao.updateById(p);
}

@Override
public boolean deleteProduct(int did) {
	return pdao.deleteById(did);
}

@Override
public List<Product> displayInRange(int start, int end) {
	return pdao.getInRange(start,end);
}


}
