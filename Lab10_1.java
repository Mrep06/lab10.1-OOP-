public class Lab10_1 {
    public static void main(String[] args) {
        System.out.println("--- Testing Shape Factory Restrictions ---");

        // ทดสอบสร้าง Circle 3 ครั้ง (ควรผ่าน 2, ติด Limit 1)
        createAndDraw(ShapeFactory.TYPE_CIRCLE);
        createAndDraw(ShapeFactory.TYPE_CIRCLE);
        createAndDraw(ShapeFactory.TYPE_CIRCLE);

        // ทดสอบสร้าง Triangle 2 ครั้ง (ควรผ่านหมด)
        createAndDraw(ShapeFactory.TYPE_TRIANGLE);
        createAndDraw(ShapeFactory.TYPE_TRIANGLE);

        // ทดสอบสร้าง Ellipse (ควรติด Total Limit เพราะรวมตอนนี้ได้ 4 ชิ้นแล้ว ถ้าสร้างอีก 1 จะครบ 5)
        createAndDraw(ShapeFactory.TYPE_ELLIPSE); // ชิ้นที่ 5 (ผ่าน)
        createAndDraw(ShapeFactory.TYPE_ELLIPSE); // ชิ้นที่ 6 (ติด Total Limit 5)
    }

    // Helper method สำหรับช่วยเรียกและแสดงผล
    private static void createAndDraw(int type) {
        Shape s = ShapeFactory.getShape(type);
        if (s != null) {
            s.draw();
        }
    }
}