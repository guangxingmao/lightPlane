package com.world.lightningplane;

/**
 * 战机数据模型类
 * 定义战机的属性和特性
 */
public class PlaneData {
    
    private int id;
    private String name;
    private int attackPower;
    private int defensePower;
    private int speed;
    private int health;
    private int imageResourceId;
    
    public PlaneData(int id, String name, int attackPower, int defensePower, int speed, int health, int imageResourceId) {
        this.id = id;
        this.name = name;
        this.attackPower = attackPower;
        this.defensePower = defensePower;
        this.speed = speed;
        this.health = health;
        this.imageResourceId = imageResourceId;
    }
    
    // Getter方法
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAttackPower() { return attackPower; }
    public int getDefensePower() { return defensePower; }
    public int getSpeed() { return speed; }
    public int getHealth() { return health; }
    public int getImageResourceId() { return imageResourceId; }
    
    // Setter方法
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAttackPower(int attackPower) { this.attackPower = attackPower; }
    public void setDefensePower(int defensePower) { this.defensePower = defensePower; }
    public void setSpeed(int speed) { this.speed = speed; }
    public void setHealth(int health) { this.health = health; }
    public void setImageResourceId(int imageResourceId) { this.imageResourceId = imageResourceId; }
    
    /**
     * 获取战机描述信息
     */
    public String getDescription() {
        return String.format("攻击力: %d  防御力: %d  速度: %d  生命值: %d", 
                           attackPower, defensePower, speed, health);
    }
    
    /**
     * 获取战机战斗力评分
     */
    public int getCombatPower() {
        return attackPower + defensePower + speed + health;
    }
}
