package com.CHAKRAY.JrDev.Model;

import jakarta.persistence.Embeddable;

@Embeddable
public class Address {
	int Id;
	String Name;
	String Street;
	String Country_Code;
}
