class EMP
{
    //private fields
    private int ID;
    private String name;
    //Setter methods
    public void setID(int ID)
    {
        this.ID = ID;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public int getID()
    {
        return ID;
    }
    public String getName()
    {
        return name;
    }
    public static void main(String args[])
    {
        EMP obj = new EMP();
        obj.setID(101);
        obj.setName("Saloni");
        System.out.println("Employee ID:"+obj.getID());
        System.out.println("Employee Name:"+obj.getName());
    
    }
}