import java.util.Random;

public class Numbers {

    int start, end;
    public enum months{
        styczen,
        luty,
        marzec,
        kwiecien,
        maj,
        czerwiec,
        lipiec,
        sierpien,
        wrzesien,
        pazdziernik,
        listopad,
        grudzien
    };

    Numbers(int s, int e){
        this.start = s;
        this.end = e;
    }

    public void sequence(){
        int start = Math.min(this.start, this.end);
        int end = Math.max(this.start,this.end);

        System.out.print("Sequence asc: ");

        for(int i = start; i <= end; i++) {
            System.out.print(i + " ");
        }
        System.out.print("\nSequence desc: ");

        for(int i = end; i >= start; i--){
            System.out.print(i + " ");
        }
    }

    public void onlyEven(){
        int start = Math.min(this.start, this.end);
        int end = Math.max(this.start,this.end);
        int counter = 0;

        System.out.print("Only even asc: ");

        for(int i = start; i <= end; i++){
            if(i%2 ==0){
                System.out.print(i + " ");
                counter++;
            }
        }

        System.out.print("\nOnly even desc: ");
        for(int i = end; i >= start; i--){
            if(i%2 ==0) {
                System.out.print(i + " ");
            }
        }
        System.out.println("\nDisplayed " +counter + " nums");
    }

    public void onlyOdd(){
        int start = Math.min(this.start, this.end);
        int end = Math.max(this.start,this.end);
        int counter = 0;

        System.out.print("Only odd asc: ");

        for(int i = start; i <= end; i++){
            if(i%2 ==1){
                System.out.print(i + " ");
                counter++;
            }
        }

        System.out.print("\nOnly odd desc: ");
        for(int i = end; i >= start; i--){
            if(i%2 ==1) {
                System.out.print(i + " ");
            }
        }
        System.out.println("\nDisplayed " +counter + " nums");
    }

    public void sequenceWithJump(int jump){
        int start = Math.min(this.start, this.end);
        int end = Math.max(this.start,this.end);
        int counter = 0;

        System.out.print("Sequence with jump asc: ");

        for(int i = start; i <= end; i+=jump){
                System.out.print(i + " ");
                counter++;
        }

        System.out.print("\nSequence with jump desc: ");
        for(int i = end; i >= start; i-=jump){
                System.out.print(i + " ");
        }
        System.out.println("\nDisplayed " +counter + " nums");
    }

    public void sequenceWithUnicode(int jump){
        int start = Math.min(this.start, this.end);
        int end = Math.max(this.start,this.end);
        int counter = 0;

        System.out.print("Sequence with unicode asc: ");

        for(int i = start; i <= end; i+=jump){
            System.out.print(i + " : " + (char) i + ", ");
            counter++;
        }

        System.out.print("\nSequence with unicode desc: ");
        for(int i = end; i >= start; i-=jump){
            System.out.print(i + " : " + (char) i + ", ");
        }
        System.out.println("\nDisplayed " +counter + " nums");
    }

    public void displayRand(int iterations){
        Random rand = new Random();
        int start = Math.min(this.start, this.end);
        int end = Math.max(this.start,this.end);
        System.out.print("Random nums from " + this.start + " to " + this.end + ": ");
        for(int i = 0; i < iterations ; i++){
            System.out.print(rand.nextInt(start,end+1)+" ");
        }
    }

    public void displayRandWithUnicode(int iterations){
        Random rand = new Random();
        int start = Math.min(this.start, this.end);
        int end = Math.max(this.start,this.end);
        System.out.print("Random nums with unicode from " + this.start + " to " + this.end + ": ");
        for(int i = 0; i < iterations ; i++){
            int r = rand.nextInt(start,end+1);
            System.out.print(r +" : " + (char) r + ", ");
        }
    }


    public void displayMonths(){
        int start = Math.min(this.start, this.end);
        int end = Math.max(this.start,this.end);
        System.out.println("Months: ");
        for(int i = start; i <= end; i++){
            System.out.print(months.values()[i-1] + " ");
        }
    }

    public void displayRandomMonths(int iterations){
        Random rand = new Random();
        System.out.println("Random months: ");
        for(int i = 0; i < iterations ; i++){
            int r = rand.nextInt(1,12);
            System.out.print(months.values()[r] + " ");
        }
    }
}