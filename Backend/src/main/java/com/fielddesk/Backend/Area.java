package com.fielddesk.Backend;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Area {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String type; //ZONE,BLOCK,STREET
    private Long parentId; //Zone ke liye null
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() {return type;}
    public void setType(String type) {this.type = type;}
    public Long getParentId() {return parentId;}
    public void setParentId(Long parentId) { this.parentId = parentId;}
}

