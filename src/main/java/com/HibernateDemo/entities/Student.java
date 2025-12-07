package com.HibernateDemo.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity  
@Table(name= "Student")
public class Student {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    
	    @Column(name = "Student_id")
	    private long id;
	    
	    @Column(name = "Student_name", length = 100, nullable = false, unique = true)
	    private String name;

	    @Column(name = "phone", nullable = false)
	    private int phone;

	    @Column(name = "fatherName", length = 255)
	    private String fatherName;
	    
	    @Column(name = "Student_collage", length = 100)
	    private String collage;

	    @Column(name = "about", columnDefinition = "TINYTEXT")
	    private String about;

	    @Column(name = "active", nullable = false)
	    private boolean active;
	    
	    @OneToMany(mappedBy = "student", fetch=FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval =true)
	    private List<Certificate> certificate = new ArrayList<>();
	    
	    @OneToMany(mappedBy ="course", fetch= FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
	    private List<Course> course = new ArrayList<>();
	    
//////////////////////////////////////////////////////////////////////////////////

	    public long getId() {
			return id;
		}

		public void setId(long id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public int getPhone() {
			return phone;
		}

		public void setPhone(int phone) {
			this.phone = phone;
		}

		public String getFatherName() {
			return fatherName;
		}

		public void setFatherName(String fatherName) {
			this.fatherName = fatherName;
		}

		public String getCollage() {
			return collage;
		}

		public void setCollage(String collage) {
			this.collage = collage;
		}

		public String getAbout() {
			return about;
		}

		public void setAbout(String about) {
			this.about = about;
		}

		public boolean isActive() {
			return active;
		}

		public void setActive(boolean active) {
			this.active = active;
		}
 
}

