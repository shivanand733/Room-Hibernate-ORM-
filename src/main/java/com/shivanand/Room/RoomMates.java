package com.shivanand.Room;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table
public class RoomMates {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
@Column
	String name;
@Column
	String mail;
@Column
	String phone;
@Column
	String location;
@Column
	double rent;
@Column
	String sharingLocation;
@Column
	String owner;
	
	public RoomMates() {
		// TODO Auto-generated constructor stub
	}

	public RoomMates(int id, String name, String mail, String phone, String location, double rent,
			String sharingLocation, String owner) {
		super();
		this.id = id;
		this.name = name;
		this.mail = mail;
		this.phone = phone;
		this.location = location;
		this.rent = rent;
		this.sharingLocation = sharingLocation;
		this.owner = owner;
	}

	public RoomMates(String name, String mail, String phone, String location, double rent, String sharingLocation,
			String owner) {
		super();
		this.name = name;
		this.mail = mail;
		this.phone = phone;
		this.location = location;
		this.rent = rent;
		this.sharingLocation = sharingLocation;
		this.owner = owner;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public double getRent() {
		return rent;
	}

	public void setRent(double rent) {
		this.rent = rent;
	}

	public String getSharingLocation() {
		return sharingLocation;
	}

	public void setSharingLocation(String sharingLocation) {
		this.sharingLocation = sharingLocation;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	@Override
	public String toString() {
		return "RoomMates [id=" + id + ", name=" + name + ", mail=" + mail + ", phone=" + phone + ", location="
				+ location + ", rent=" + rent + ", sharingLocation=" + sharingLocation + ", owner=" + owner + "]";
	}
	
	
	
	
}
