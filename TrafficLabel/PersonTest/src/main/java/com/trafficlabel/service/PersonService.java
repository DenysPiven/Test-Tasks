package com.trafficlabel.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.trafficlabel.dto.Person;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class PersonService {

    public Optional<Person> getPerson(int id) {
        return PersonProvider.getAllPersons().stream()
            .filter(person -> person.id == id)
            .findFirst();
    }

    public double getAverageAge() {
        return PersonProvider.getAllPersons().stream()
                .filter(person -> person.age != null)
            .mapToDouble(person -> person.age)
            .average()
            .orElse(Double.NaN);
    }

    public Map<String, List<Person>> getPersonWithSameLastName() {

        Map<String, List<Person>> result = PersonProvider.getAllPersons().stream()
                .collect(Collectors.groupingBy(Person::getLastName));
        result.entrySet().removeIf(entry -> entry.getValue().size() <= 1);

        return result;
    }
}
