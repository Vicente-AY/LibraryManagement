package org.example.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "members")
public class Member {

    @Id
    @Column(name = "member_num")
    private Integer member_num;

    @Column(name = "first_name")
    private String first_name;

    @Column(name = "last_name")
    private String last_name;

    @Column(name = "birth_date")
    private LocalDate birth_date;

    @Column(name = "phone")
    private String phone;

    @OneToMany(mappedBy = "member")
    private List<Loan> loans = new ArrayList<Loan>();

    //Constructores

    public Member (){}

    public Member(Integer member_num, String first_name, String last_name, LocalDate birth_date, String phone){

        this.member_num = member_num;
        this.first_name = first_name;
        this.last_name = last_name;
        this.birth_date = birth_date;
        this.phone = phone;

    }

    //Getters y setters

    public Integer getMember_num(){
        return member_num;
    }
    public void setMember_num(Integer member_num){
        this.member_num = member_num;
    }
    public String getFirst_name(){
        return first_name;
    }
    public void setFirst_name(String first_name){
        this.first_name = first_name;
    }
    public String getLast_name(){
        return last_name;
    }
    public void setLast_name(String last_name){
        this.last_name = last_name;
    }
    public LocalDate getBirth_date(){
        return birth_date;
    }
    public void setBirth_date(LocalDate birth_date){
        this.birth_date = birth_date;
    }
    public String getPhone(){
        return phone;
    }
    public void setPhone(String phone){
        this.phone = phone;
    }
    public List<Loan> getLoans(){
        return loans;
    }
    public void setLoans(List<Loan> loans){
        this.loans = loans;
    }
}
