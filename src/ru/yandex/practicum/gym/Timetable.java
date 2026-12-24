package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private HashMap<DayOfWeek, TreeMap<TimeOfDay, TrainingSession>> timetable;

    public Timetable() {
        this.timetable = new HashMap<>();
        for (DayOfWeek day : DayOfWeek.values()) {
            this.timetable.put(day, new TreeMap<>());
        }
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {

        TreeMap<TimeOfDay, TrainingSession> dayOfWeek = timetable.get(trainingSession.getDayOfWeek());

        dayOfWeek.put(trainingSession.getTimeOfDay(), trainingSession);
    }

    public TreeMap<TimeOfDay, TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {

        return this.timetable.get(dayOfWeek);
    }

    public TrainingSession getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {


        return this.timetable.get(dayOfWeek).get(timeOfDay);
    }

    public int getCountByCoaches(Coach targetCoach) {
        int groupCounter = 0;
        for (TreeMap<TimeOfDay, TrainingSession> day : this.timetable.values()) {
            for (TrainingSession session : day.values()) {
                if (session.getCoach().equals(targetCoach)) {
                    groupCounter++;
                }
            }
        }
        return groupCounter;
    }
}
