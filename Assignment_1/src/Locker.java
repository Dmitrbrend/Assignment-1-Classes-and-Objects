public class Locker{
    int number;
    int size;
    Student owner;
    public Locker(int number, int size){
         this.number = number;
         this.size = size;
    }
    public void status(Locker[] b, int n){
        for(int i = 0; i < n; i++){
        if(b[i].isFree(b[i])){
            System.out.println("Locker " + b[i].number + " (" + b[i].size + " l" +"): " + "free");
         }else{
            System.out.println("Locker " + b[i].number + " (" + b[i].size + " l" +"): " + b[i].owner.name + ", bag " + b[i].owner.bagSize + " l");
         }
        }
    }
    public boolean isFree(Locker l){
         if(l.owner == null){
            return true;
         }
         return false;
    }
    public void addName(Locker m, String p){
        m.owner.name = p;
    }

}