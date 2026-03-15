public class ShapeFactory {
    // กำหนดค่าคงที่ (Constants)
    public static final int TYPE_CIRCLE = 0;
    public static final int TYPE_TRIANGLE = 1;
    public static final int TYPE_ELLIPSE = 2;

    // ตัวแปรเก็บจำนวนที่สร้างไปแล้ว (Static เพื่อให้คงค่าไว้)
    private static int circleCount = 0;
    private static int triangleCount = 0;
    private static int ellipseCount = 0;
    private static int totalCount = 0;

    // ข้อจำกัด (Limits)
    private static final int MAX_PER_TYPE = 2;
    private static final int MAX_TOTAL = 5;

    public static Shape getShape(int shapeType) {
        // 1. ตรวจสอบขีดจำกัดรวม
        if (totalCount >= MAX_TOTAL) {
            System.out.println("Error: Cannot create more shapes. Total limit (5) reached.");
            return null;
        }

        // 2. ตรวจสอบและสร้างตามประเภท
        switch (shapeType) {
            case TYPE_CIRCLE:
                if (circleCount < MAX_PER_TYPE) {
                    circleCount++;
                    totalCount++;
                    return new Circle();
                } else {
                    System.out.println("Error: Circle limit (2) reached.");
                }
                break;

            case TYPE_TRIANGLE:
                if (triangleCount < MAX_PER_TYPE) {
                    triangleCount++;
                    totalCount++;
                    return new Triangle();
                } else {
                    System.out.println("Error: Triangle limit (2) reached.");
                }
                break;

            case TYPE_ELLIPSE:
                if (ellipseCount < MAX_PER_TYPE) {
                    ellipseCount++;
                    totalCount++;
                    return new Ellipse();
                } else {
                    System.out.println("Error: Ellipse limit (2) reached.");
                }
                break;

            default:
                System.out.println("Error: Unknown shape type.");
        }

        return null;
    }
}