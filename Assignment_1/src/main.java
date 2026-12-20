import java.util.Scanner;
public class main{
    public static void main(String[] a){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        LockerRoom s = new LockerRoom(n);
        
        boolean IsNotproblem = true;
        for(int i = 0; i < n; i++){
            int sizeB = in.nextInt();
            if(sizeB < 1 || sizeB > 100){
                System.out.println("Error: a locker size must be 1-100");
                IsNotproblem = false;
                break;
            }
            s.addLocker(s.lockers, i + 1, sizeB);
        }
       if(IsNotproblem && n > 0){
        s.lockers[0].status(s.lockers, n);
       }
       in.nextLine();
       String[] words = in.nextLine().split(" "); 
            if(words[0].equals("put")){
                int size = Integer.parseInt(words[2]);
                Student x = new Student(words[1], size);
                int alreadyThere = 0;
                for(int i = 0; i < s.lockers.length; i++){
                    if(s.lockers[i].isFree(s.lockers[i]) == false){
                        if(s.lockers[i].owner.name.equals(x.name)){
                            System.out.println("Error: " + x.name +" already has a locker");
                            break;
                        }
                    }
                    alreadyThere += 1;
                }
                if (x.bagSize > 100 || x.bagSize < 1) {
                   System.out.println("Error: a bag must have 1-100 l");
                }else if(alreadyThere == s.lockers.length){
                    s.put(x, s);
                }
                
        }else if(words[0].equals("take")){
            s.take(s, words);
        }else if(words[0].equals("status")){
            s.lockers[0].status(p, n);
        }else if(words[0].equals("where")){
            s.where(s, words);
        }else if(words[0].equals("report")){
            s.report(s, n);
        }
      }
    }

 

