
package streams;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Functional Stream pipelines for Student analytics and numeric streams.
 */
public class StreamAnalytics {

    /**
     * Returns students with grade strictly greater than the threshold.
     */
    public List<Student> getHighScoringStudents(List<Student> students) {
        return students.stream()
                .filter(s -> s.getGrade() > StreamConfig.GRADE_THRESHOLD)
                .collect(Collectors.toList());
    }

    /**
     * Returns student names converted to uppercase and sorted alphabetically.
     */
    public List<String> getUpperCaseSortedNames(List<Student> students) {
        return students.stream()
                .map(s -> s.getName().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Computes the average grade across all students.
     */
    public double getAverageGrade(List<Student> students) {
        return students.stream()
                .mapToDouble(Student::getGrade)
                .average()
                .orElse(0.0);
    }

    /**
     * Computes cubes for integers in the given range.
     */
    public List<Integer> getCubesInRange(int startInclusive, int endInclusive) {
        return IntStream.rangeClosed(startInclusive, endInclusive)
                .map(n -> n * n * n)
                .boxed()
                .collect(Collectors.toList());
    }

    /**
     * Generates unique random integers from 1 to 5.
     */
    public List<Integer> generateUniqueRandoms(int count) {
        return Stream.generate(Math::random)
                .map(n -> (int) (n * 5 + 1))
                .limit(count)
                .distinct()
                .collect(Collectors.toList());
    }
}
