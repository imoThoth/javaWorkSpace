package structural.adapter;

interface USBCDevice {
    void usb_C_Connection();
}

class USBBDevice {
    void microUsbConnection(){
        System.out.println("Connected to micro usb");
    }
}

class USBBToUSBCAdapter implements USBCDevice {

    private USBBDevice microUsb = new USBBDevice();

    public USBBToUSBCAdapter(USBBDevice microUsbDevice){
        this.microUsb = microUsbDevice;
        System.out.println("USBC Connected");
    }

    @Override
    public void usb_C_Connection() {
        microUsb.microUsbConnection();
    }
}

public class AdapterUSBSolution {

    public static void main(String[] args) {

        USBBDevice oldPhone = new USBBDevice();
        USBBToUSBCAdapter newAdapter = new USBBToUSBCAdapter(oldPhone);

        newAdapter.usb_C_Connection();
    }

}
