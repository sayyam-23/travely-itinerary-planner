package ui;

import model.Event;
import model.EventLog;

public class Main {
    public static void main(String[] args) throws Exception {
        new ItineraryUi();
    }

private void printLog() {
    EventLog log = EventLog.getInstance();
    for (Event next : log) {
        System.out.println(next);
    }
}
}