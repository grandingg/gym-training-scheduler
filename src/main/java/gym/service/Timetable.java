package gym.service;

import gym.model.*;
import gym.enums.*;
import java.util.*;

public class Timetable {

    private Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable;

    public Timetable() {
        timetable = new HashMap<>();
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {

        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();

        if (!timetable.containsKey(day)) {
            TreeMap<TimeOfDay, List<TrainingSession>> dayTrainings = new TreeMap<>();
            List<TrainingSession> sessions = new ArrayList<>();
            sessions.add(trainingSession);
            dayTrainings.put(time, sessions);
            timetable.put(day, dayTrainings);

        } else {
            Map<TimeOfDay, List<TrainingSession>> dayTrainings = timetable.get(day);

            if (!dayTrainings.containsKey(time)) {
                List<TrainingSession> sessions = new ArrayList<>();
                sessions.add(trainingSession);
                dayTrainings.put(time, sessions);
            } else {
                dayTrainings.get(time).add(trainingSession);
            }

        }
    }

    public Map<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        TreeMap<TimeOfDay, List<TrainingSession>> dayTrainings = timetable.get(dayOfWeek);

        if (dayTrainings == null) {
            return new TreeMap<>();
        }

        return dayTrainings;
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, List<TrainingSession>> dayTrainings = timetable.get(dayOfWeek);

        if (dayTrainings == null) {
            return new ArrayList<>();
        }

        List<TrainingSession> sessions = dayTrainings.get(timeOfDay);

        if (sessions == null) {
            return new ArrayList<>();
        }

        return sessions;
    }

    public List<Map.Entry<Coach, Integer>> getCountByCoaches() {
        HashMap<Coach, Integer> counter = new HashMap<>();

        for (TreeMap<TimeOfDay, List<TrainingSession>> dayTrainings : timetable.values()) {
            for (List<TrainingSession> sessions : dayTrainings.values()) {
                for (TrainingSession session : sessions) {
                    Coach coach = session.getCoach();
                    counter.put(coach, counter.getOrDefault(coach, 0) + 1);
                }
            }
        }

        List<Map.Entry<Coach, Integer>> list = new ArrayList<>(counter.entrySet());

        list.sort(new Comparator<Map.Entry<Coach, Integer>>() {

            @Override
            public int compare(Map.Entry<Coach, Integer> o1, Map.Entry<Coach, Integer> o2) {
                return o2.getValue().compareTo(o1.getValue());
            }
        });

        return list;

    }

}
