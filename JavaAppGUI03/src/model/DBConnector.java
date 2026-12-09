/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 *
 * @author Administrator
 */
public class DBConnector {
    String server, user, password, database;
    private Connection dbconn;
    
    public DBConnector(String server, String user, String password, String database) {
        this.server = server;
        this.user = user;
        this.password = password;
        this.database = database;
    }
       
    public boolean connect() {
        try {
            // This will load the MySQL driver, each DB has its own driver
            Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
            // Setup the connection with the DB
            dbconn = DriverManager.getConnection("jdbc:mysql://"+server+"/"+database+"?"
                            + "useLegacyDatetimeCode=false&serverTimezone=Europe/Athens&useUnicode=true&characterEncoding=utf-8&user="+user+"&password="+password);
    
        } catch (Exception e) {
            System.out.println("In connect():"+e.toString());
            return false;
        }
        return true;
    }
    
    public void close() {
        try {
            dbconn.close();
        } catch (Exception e) {   
        
        } 
    }
    
    public ArrayList<Tmima> getTmimata() {
        PreparedStatement ps = null;
        ResultSet rs = null;
        ArrayList<Tmima> ac = new ArrayList<Tmima>();
        Tmima c;
        
        try {
            ps = dbconn.prepareStatement("select * from tmima");
            rs = ps.executeQuery();
            
            while (rs != null && rs.next()) {
                c = new Tmima(rs.getLong(1), rs.getString(2),rs.getLong(3));
                
                
                ac.add(c);
            }
            return ac;
            
        } catch (Exception e) {   
        
        } 
        return null;
    } 
    public ArrayList<Ergazomenos> getErgazomenoi() {
        PreparedStatement ps = null;
        ResultSet rs = null;
        ArrayList<Ergazomenos> ac = new ArrayList<Ergazomenos>();
        Ergazomenos c;
        
        try {
            ps = dbconn.prepareStatement("select * from ergazomenos");
            rs = ps.executeQuery();
            
            while (rs != null && rs.next()) {
                c = new Ergazomenos(rs.getLong(1), rs.getString(2), rs.getString(3), rs.getInt(4), rs.getLong(5));
                
                
                ac.add(c);
            }
            return ac;
            
        } catch (Exception e) {   
        
        } 
        return null;
    } 
 /*
    public ArrayList<Office> offices() {
        PreparedStatement ps = null;
        ResultSet rs = null;
        ArrayList<Office> alo = new ArrayList<Office>();
        Office o;

        try {
            ps = dbconn.prepareStatement("select * from offices");
            rs = ps.executeQuery();

            while (rs != null && rs.next()) {
                //Δημιούργησε ένα στιγμιότυπο Office
                //με τα στοιχεία της τρέχουσας εγγραφής
                o = new Office();
                o.setOfficeCode(rs.getString(1));
                o.setCity(rs.getString(2));
                o.setPhone(rs.getString(3));
                o.setAL1(rs.getString(4));
                o.setAL2(rs.getString(5));
                o.setState(rs.getString(6));
                o.setCountry(rs.getString(7));
                o.setPostalCode(rs.getString(8));
                o.setTerritory(rs.getString(9));
                
                //Πρόσθεσε το στιγμιότυπο στην Λίστα
                alo.add(o);
                //System.out.println(rs.getString(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getString(4));
            }
            return alo;

        } catch (Exception e) {

        }
        return null;

    }
    
    public ArrayList<Office> officesByCountry(String c) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        ArrayList<Office> alo = new ArrayList<Office>();
        Office o;
        
        try {
            ps = dbconn.prepareStatement("select * from offices where country like ?");
            ps.setString(1, c);
            
            rs = ps.executeQuery();
            
            while (rs != null && rs.next()) {
                //Δημιούργησε ένα στιγμιότυπο Office
                //με τα στοιχεία της τρέχουσας εγγραφής
                o = new Office();
                o.setOfficeCode(rs.getString(1));
                o.setCity(rs.getString(2));
                o.setPhone(rs.getString(3));
                o.setAL1(rs.getString(4));
                o.setAL2(rs.getString(5));
                o.setState(rs.getString(6));
                o.setCountry(rs.getString(7));
                o.setPostalCode(rs.getString(8));
                o.setTerritory(rs.getString(9));
                
                //Πρόσθεσε το στιγμιότυπο στη Λίστα
                alo.add(o);
                //System.out.println(rs.getLong(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4));
            }
            return alo;
            
        } catch (Exception e) {   
        
        } 
        return null;

    }
    
    public ArrayList<Payments> paymentsByChekNumber(String cn) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        ArrayList<Payments> alo = new ArrayList<Payments>();
        Payments o;
        
        try {
            ps = dbconn.prepareStatement("select * from payments where checkNumber like ?");
            ps.setString(1, cn);
            
            rs = ps.executeQuery();
            
            while (rs != null && rs.next()) {
                //Δημιούργησε ένα στιγμιότυπο Office
                //με τα στοιχεία της τρέχουσας εγγραφής
                o = new Payments();
                o.setCustNum(rs.getLong(1));
                o.setCheckNum(rs.getString(2));
                o.setPaymentDate(rs.getDate(3));
                o.setAmount(rs.getDouble(4));
                //Πρόσθεσε το στιγμιότυπο στη Λίστα
                alo.add(o);
                //System.out.println(rs.getLong(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4));
            }
            return alo;
            
        } catch (Exception e) {   
        
        } 
        return null;

    }    
    
    public void updatePayments(Payments p) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            ps = dbconn.prepareStatement("update payments set amount=? where customerNumber=? and checkNumber=?");
            ps.setDouble(1, p.getAmount());
            ps.setLong(2, p.getCustNum());
            ps.setString(3, p.getCheckNum());
            
            int r = ps.executeUpdate();
            System.out.println("Γραμμές που ενημερώθηκαν="+r);
            
        } catch (Exception e) {   
        
        } 
    }
    
    public void insertPayment(Payments p) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            ps = dbconn.prepareStatement("insert into payments values (?, ?, ?, ?)");
            ps.setLong(1, p.getCustNum());
            ps.setString(2, p.getCheckNum());
            ps.setDate(3, p.getPaymentDate());
            ps.setDouble(4, p.getAmount());
            
            int r = ps.executeUpdate();
            System.out.println("Πληρωμές που εισήχθηκαν "+r);
            
        } catch (Exception e) {   
        
        } 
    }
        
    public void deletePayments(long custN, String checkN) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            ps = dbconn.prepareStatement("delete from payments where customerNumber=? and checkNumber=?");
            ps.setLong(1, custN);
            ps.setString(2, checkN);
            
            int r = ps.executeUpdate();
            System.out.println("Γραμμές που διαγράφηκαν="+r);
            
            
        } catch (Exception e) {   
        
        }         
    }
    
    public void insertOffice(Office o) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        long max;

        try {
            ps = dbconn.prepareStatement("select officeCode from offices");
            rs = ps.executeQuery();
            
            max = 1;
            while (rs != null && rs.next()) {
                if (rs.getLong(1) > max)
                    max = rs.getLong(1);
            }
            ps.close();
            System.out.println("Μέγιστο = "+max);
            max = max+1;
            
            ps = dbconn.prepareStatement("insert into offices values (?, ?, ?, ?, ?, ?, ?, ?, ?)");
            ps.setString(1, max+"");
            ps.setString(2, o.getCity());
            ps.setString(3, o.getPhone());
            ps.setString(4, o.getAL1());
            ps.setString(5, o.getAL2());
            ps.setString(6, o.getState());
            ps.setString(7, o.getCountry());
            ps.setString(8, o.getPostalCode());
            ps.setString(9, o.getTerritory());
            
            int r = ps.executeUpdate();
            System.out.println("Γραμμές που προστέθηκαν="+r);
            ps.close();
        } catch (Exception e) {
            System.out.println(e.toString());
        }

    } 
    
    public void updateOffice(Office o) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        long max;

        try {
            ps = dbconn.prepareStatement("update offices set city=?, phone=?, addressLine1=?, addressLine2=?, state=?, country=?, postalCode=?, territory=? where officeCode=?");
            ps.setString(1, o.getCity());
            ps.setString(2, o.getPhone());
            ps.setString(3, o.getAL1());
            ps.setString(4, o.getAL2());
            ps.setString(5, o.getState());
            ps.setString(6, o.getCountry());
            ps.setString(7, o.getPostalCode());
            ps.setString(8, o.getTerritory());
            ps.setString(9, o.getOfficeCode());
            
            int r = ps.executeUpdate();
            System.out.println("Γραμμές που ενημερώθηκαν="+r);
            ps.close();
        } catch (Exception e) {
            System.out.println(e.toString());
        }

    }
    
    public void deleteOffice(String code) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        System.out.println("deleteOffice("+code+")");
        try {
            ps = dbconn.prepareStatement("delete from offices where officeCode=?");
            ps.setString(1, code);
            int r = ps.executeUpdate();
            System.out.println("Γραμμές που διαγράφηκαν="+r);
            
        } catch (Exception e) {   
            System.out.println(e.toString());
        }         
    }
    
    public ArrayList<Employee> getOfficeEmployees(String oc) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        ArrayList<Employee> ale = new ArrayList<Employee>();
        Employee e;
        
        try {
            ps = dbconn.prepareStatement("select * from employees where officeCode like ?");
            ps.setString(1, oc);
            
            rs = ps.executeQuery();
            
            while (rs != null && rs.next()) {
                //Δημιούργησε ένα στιγμιότυπο Office
                //με τα στοιχεία της τρέχουσας εγγραφής
                e = new Employee();
                e.setENum(rs.getLong(1));
                e.setLN(rs.getString(2));
                e.setFN(rs.getString(3));
                e.setExtension(rs.getString(4));
                e.setEmail(rs.getString(5));
                e.setOffCode(rs.getString(6));
                e.setRepTo(rs.getLong(7));
                e.setJobTitle(rs.getString(8));
                
                //Πρόσθεσε το στιγμιότυπο στη Λίστα
                ale.add(e);
                //System.out.println(rs.getLong(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4));
            }
            return ale;
            
        } catch (Exception ex) {   
        
        } 
        return null;

    }
    */
}
