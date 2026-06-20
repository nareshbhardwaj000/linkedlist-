public class LinkedList {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;

        }  
    }
    public static Node head ;
    public static Node tail; 
    public static int size;   
    public void addfirst(int data){
        // step first creat a new node 
        Node newNode= new Node(data);
size++;
        if( head==null){
            head= tail=newNode;
            return;
        }
        // step second next tohead 
        newNode.next=head;
        // head to newnode 
        head=newNode;

    }
    public void addlast(int data){
        Node  newNode = new Node( data );
        size++;
                if(head ==null){
            head=tail=newNode;
            return;
        } 
        tail.next= newNode;
        tail=newNode; 
    }
    public void add(int idx, int data ){
        if(idx==0){
            addfirst(data);
            return;
        }
        Node newnode=new Node(data);
        size++;
        Node temp=head;
        int i=0;
        while(i<idx-1){
            temp= temp.next;
            i++;
        }
        newnode.next=temp.next;
        temp.next=newnode;
    }
    public int  removefirst(){
        // specia; cases 
        if(size==0){
            System.out.print("ll is empty");
            return Integer.MIN_VALUE;
        }
        else if(size==1){
            int val =head.data;
            head=tail=null;
            size=0;
            return val;
        }
        int val=head.data;

        head=head.next;
        size--; 
        return val;
    }
    public void print(){
         if(head==null){
            System.out.print("ll is empty");
            return;
         }
         Node temp=head;
         while(temp != null){
            System.out.print(temp.data+" ");
            temp=temp.next;
         }
         System.out.println();
    }
    public int  removelast(){
        if(size==0){
            System.out.print("ll is empty");
            return Integer.MIN_VALUE;
        }
        else if(size==1){
            int val=head.data;
            head=tail=null;
            size=0;
            return val;
        }
        Node prev= head;
        for(int i=0;i<size-2;i++){
            prev=prev.next;
        }
        int val=prev.next.data;// store data
        prev.next=null;// tail ko null kr diya 
        tail=prev;// previous ko last bna diya 
        size--;// size ko ghata diya h 
        return val;// value ko return kr diya 
    }
    public  int  itrsearch(int key){
        Node temp=head;
        int i=0;
        while( temp!=null){
            if(temp.data==key){
                return i;
            }
            temp=temp.next;
            i++;
        }
        return -1;
    }
    public int helper(Node head, int key){
if(head==null){
    return -1;
}
if(head.data==key){
    return 0;
}
int idx=helper(head.next,key);
if(idx == -1){
    return -1;
}
return idx+1;
    }
    public int recsearch(int key){
        return helper(head,key);
    }
    public void reverse(){
        Node prev=null;
        Node curr=tail=head ;
        Node next;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        head=prev;

    }
    public void deleteNthfromend(int n){

    }
    public static void main(String args[]){
        LinkedList ll =new LinkedList();
         ll.addfirst(1);
         ll.print();
         ll.addfirst(2);
         ll.addlast(3);
         ll.print();
         ll.addlast(4);
         ll.add(2,6);
        System.out.println(ll.size);
        ll.removefirst();
 ll.print();
ll.removelast();
ll.print();

System.out.print( ll.itrsearch(3));
System.out.println();  
System.out.print(ll.recsearch(4));
ll.reverse();
    ll.print();

    }
     
}
