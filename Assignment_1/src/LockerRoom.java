public class LockerRoom{
    Locker[] lockers;
    int count;



    public LockerRoom(int capacity){
        this.lockers = new Locker[capacity];
    }


    public void addLocker(Locker[] x, int index, int sizel){

          x[index - 1] = new Locker(index, sizel);

    }




    public void put(Student a, LockerRoom d){
        for(int i = 1; i < d.lockers.length; i++){
            int g = i;
            while(g > 0 && (d.lockers[g].size < d.lockers[g-1].size 
                    || (d.lockers[g].size == d.lockers[g-1].size && d.lockers[g].number < d.lockers[g-1].number))){
                Locker c = d.lockers[g];
                d.lockers[g] = d.lockers[g-1];
                d.lockers[g-1] = c;
                g--;
            }
        }
        boolean placed = false;
    
        if(a.bagSize >= 1 && d.lockers[0].size >= a.bagSize){
            for(int j = 0; j < d.lockers.length; j++){
                if(d.lockers[j].isFree(d.lockers[j])){
                    d.lockers[j].owner = a;
                    System.out.println(d.lockers[j].owner.name + " -> locker " + d.lockers[j].number + " (" + d.lockers[j].size + " l)");
                    placed = true;
                    break;
                }
            }
            if(!placed){
                System.out.println("Error: no free locker for " + a.name);
            }
            return;
        }
    
        if(a.bagSize > d.lockers[d.lockers.length-1].size && 100 >= a.bagSize){
            System.out.println("Error: no free locker for " + a.name);
            return;
        }
    
        for(int i = 0; i < d.lockers.length - 1; i++){
            if(d.lockers[i].size <= a.bagSize && a.bagSize <= d.lockers[i+1].size){
                if(d.lockers[i].size == a.bagSize && d.lockers[i].isFree(d.lockers[i])){
                    d.lockers[i].owner = a;
                    System.out.println(d.lockers[i].owner.name + " -> locker " + d.lockers[i].number + " (" + d.lockers[i].size + " l)");
                    placed = true;
                    break;
                } else {
                    for(int j = i + 1; j < d.lockers.length; j++){
                        if(d.lockers[j].isFree(d.lockers[j])){
                            d.lockers[j].owner = a;
                            System.out.println(d.lockers[j].owner.name + " -> locker " + d.lockers[j].number + " (" + d.lockers[j].size + " l)");
                            placed = true;
                            break;
                        }
                    }
                    break; 
                }
            }
        }
        if(!placed){
            System.out.println("Error: no free locker for " + a.name);
        }
    }




       public void take(LockerRoom s, String[] words){
        int alreadyThere = 0;
            for(int i = 0; i < s.lockers.length; i++){
                if(s.lockers[i].isFree(s.lockers[i]) == false){
                    if(s.lockers[i].owner.name.equals(words[1])){
                        s.lockers[i].owner = null;
                        System.out.println(words[1] + " took the bag from locker " + s.lockers[i].number);
                        break;
                    }
                }
                alreadyThere +=1;
            }
            if(alreadyThere == s.lockers.length){
                System.out.println("Error: " + words[1] + " has no locker");
            }
       }

       public void where(LockerRoom s, String[] words){
        int alreadyThere = 0;
            for(int i = 0; i < s.lockers.length; i++){
                if(s.lockers[i].isFree(s.lockers[i]) == false){
                    if(s.lockers[i].owner.name.equals(words[1])){
                        System.out.println(words[1] + ": locker " + s.lockers[i].number);
                        break;
                    }
                }
                alreadyThere +=1;
            }
            if(alreadyThere == s.lockers.length){
                System.out.println("Error: " + words[1] + " has no locker");
            }
       }


       public void report(LockerRoom s, int n){
        int OccupiedL = 0;
        int OccupiedV = 0;
        int OccupiedB = 0;
        int OccEmptyB = 0;
        int FreeV = 0;
        for(int i = 0; i < n; i++){
            if(s.lockers[i].isFree(s.lockers[i])){
                System.out.println("Locker " + s.lockers[i].number + " (" + s.lockers[i].size + " l" +"): " + "free");
                FreeV += s.lockers[i].size;
             }else{
                System.out.println("Locker " + s.lockers[i].number + " (" + s.lockers[i].size + " l" +"): " + s.lockers[i].owner.name + ", bag " + s.lockers[i].owner.bagSize + " l," + " empty " + (s.lockers[i].size - s.lockers[i].owner.bagSize) + " l");
                OccupiedL++;
                OccupiedB += s.lockers[i].owner.bagSize;
                OccupiedV += s.lockers[i].size;
                OccEmptyB += (s.lockers[i].size - s.lockers[i].owner.bagSize);
             }
            }
        System.out.println("Occupied lockers: "+ OccupiedL +" of " + n);
        System.out.println("Free volume: " + FreeV +" l");
        System.out.println("Occupied volume: " + OccupiedV +" l (bags " + OccupiedB +" l, empty "+ OccEmptyB+ " l)");
       }
}
// 6
// 10 20 20 30 50 80
// put Aliya 15
// put Dias 25
// put Timur 90
// put Aliya 5
// put Erlan 120 
// take Aliya 
// take Bob 
// status