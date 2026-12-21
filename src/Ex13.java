public class Ex13 extends Ex13Parinte{
    private int taskNumber;
    public void setTaskNumber(int taskNumber) {
        this.taskNumber = taskNumber + 1;
    }
    public static void main() {
        Ex13Parinte obj = new Ex13Parinte();
        obj.setTaskNumber(12);
        System.out.println(obj.getTaskNumber());
        Ex13 obj2 = new Ex13();
        obj2.setTaskNumber(12);
        System.out.println(obj2.getTaskNumber());
    }

    @Override
    public int getTaskNumber() {
        return taskNumber;
    }
}
