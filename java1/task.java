class car{
    private int wheel;
    private int light;
    private String color;
    private String size;
    private String model;
    public car(){
        this.wheel=4;
        this.color="red";
        this.light=4;
        this.size="small";
    }
        public int getwheel(){
            return wheel;
        }
        public int setwheel(int wheel){
            this.wheel=wheel;
        }
        public String getcolor(){
            return color;
        }
        public void  setcolor(){
            this.color=color;
        }
        public int getlight(){
            return light;
        }
        public void setlight(){
            this.light=light;
        }
        public String getsize(){
            return size;
        }
        public void setsize(){
            this.size=size;
        }
        public String getmodel(){
            return model;
        }
        public void setmodel(String model){
            this.model=model;
        }

    }
    public class task {
        public static void main(String[] args) {
           car tesla=new car();
           tesla.setwheel(4);
           tesla.setcolor("red");
           tesla.setlight(4);
           tesla.setsize("small");
           tesla.setmodel("model 3");


          
        }
    }
}
