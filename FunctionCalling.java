class FunctionCalling{
//     void rec(int num){
//         if(num>10){
//             return;
//         }
//         System.out.println(num);
//         rec(num+1);
//     }
//     public static void main(String args[]){
//         FunctionCalling ob=new FunctionCalling();
//         ob.rec(1);
//     }
// }


// void rec(int num){
//         if(num>10){
//             return;
//         }
//         rec(num+1);
//         System.out.println(num);
       
//     }
//     public static void main(String args[]){
//         FunctionCalling ob=new FunctionCalling();
//         ob.rec(1);
//     }
// }


 int rec(int num) {
        if (num == 0 || num == 1) {   // Base condition
            return 1;
        }
        return num * rec(num - 1);   // Recursive call
    }

    public static void main(String args[]) {
        FunctionCalling ob = new FunctionCalling();
        System.out.println(ob.rec(4));
    }
}