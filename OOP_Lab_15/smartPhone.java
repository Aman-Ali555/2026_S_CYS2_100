class smartPhone extends CellPhone implements GPS, Camera, MediaPlayer{
    public void map() {
        System.out.println("map displaying GPS interface.");
    }

    public void click() {
        System.out.println("Click displaying Camera interface.");
    }

    public void mp3() {
        System.out.println("mp3 displaying MediaPlayer interface.");
    }
}
