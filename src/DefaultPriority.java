class MyThread extends Thread
{}
class DefaultPriority
{
    public static void main(String[] args)
    {

        System.out.println(Thread.currentThread().getPriority());//5
        Thread.currentThread().setPriority(15);
        Thread.currentThread().setPriority(9);
        MyThread t=new MyThread();
        System.out.println(t.getPriority());//9
    }
}