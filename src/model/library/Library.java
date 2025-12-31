package src.model.library;

import java.io.Serializable;
import java.util.*;

public class Library implements Serializable {
    private static final long serialVersionUID = 1L;

    private String libraryId;
    private String name;
    private String address;
    private String phone;
    private String email;
    private String establishedDate;
    private int totalBooks;
    private int totalMembers;

    public Library(String libraryId, String name, String address, String phone, String email) {
        this.libraryId = libraryId;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.establishedDate = java.time.LocalDate.now().toString();
        this.totalBooks = 0;
        this.totalMembers = 0;
    }

    // Getters and Setters
    public String getLibraryId() { return libraryId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getEstablishedDate() { return establishedDate; }

    public int getTotalBooks() { return totalBooks; }
    public void setTotalBooks(int totalBooks) { this.totalBooks = totalBooks; }

    public int getTotalMembers() { return totalMembers; }
    public void setTotalMembers(int totalMembers) { this.totalMembers = totalMembers; }

    @Override
    public String toString() {
        return "Library{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", totalBooks=" + totalBooks +
                ", totalMembers=" + totalMembers +
                '}';
    }
}
