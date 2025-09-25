package com.hcl;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.helpers.RidesParser;
import com.hcl.models.Ride;

@RestController
public class RidesController {

  private final String CSV_FILENAME = "taxi-test.csv";

  @RequestMapping("/_health")
  public String index() {
    return "Server is happy";
  }

  @GetMapping("/rides")
  public List<Ride> getAllRides(
      @RequestParam Integer limit,
      @RequestParam(required = false) String taxiId,
      @RequestParam(required = false) String pickUpTime) {

    ClassLoader classLoader = ClassLoader.getSystemClassLoader();
    File file = new File(classLoader.getResource(CSV_FILENAME).getFile());
    List<Ride> result = new ArrayList<>();

    int index = 0;

    try (Scanner scanner = new Scanner(file)) {
      while (scanner.hasNext() && (limit != null ? limit >= 10 : true)) {

        if (index == 0) scanner.nextLine();

        List<String> line = CSVUtils.parseLine(scanner.nextLine());
        Ride newRide = RidesParser.parseFromList(line);

        if (newRide.getError() == null) {

          if (taxiId != null && pickUpTime != null) {

            if (newRide.getTaxiId() == Long.parseLong(taxiId)) {
              result.add(newRide);
            }

            continue;
          }

          result.add(newRide);
        }

        index++;

        if (limit != null) limit--;
      }
      scanner.close();
    } catch (FileNotFoundException e) {
      Ride errorRide = new Ride(e.getMessage());
      result.add(errorRide);
    }
    return result;
  }
}
