package com.plweb.helper;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.plweb.Player;
import com.plweb.PlayerRepository;

@Service
public class CsvImportService {

    private final PlayerRepository repository;

    @Autowired
    public CsvImportService(PlayerRepository playerRepository) {
        this.repository = playerRepository;
    }

    public void importCsv() {
        try {
            InputStream is = getClass().getResourceAsStream("/data/prem_stats.csv");
            if (is == null) {
                System.out.println("CSV file not found!");
                return;
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            String line;
            boolean skipHeader = true;

            while ((line = br.readLine()) != null) {

                if (skipHeader) {
                    skipHeader = false;
                    continue;
                }

                String[] col = line.split(",");

                Player ps = new Player();
                ps.setName(col[0]);
                ps.setNation(col[1]);
                ps.setPos(col[2]);
                ps.setAge(Integer.parseInt(col[3]));
                ps.setMp(Integer.parseInt(col[4]));
                ps.setStarts(Integer.parseInt(col[5]));
                ps.setMin(Double.parseDouble(col[6]));
                ps.setGls(Double.parseDouble(col[7]));
                ps.setAst(Double.parseDouble(col[8]));
                ps.setPk(Double.parseDouble(col[9]));
                ps.setCrdy(Double.parseDouble(col[10]));
                ps.setCrdr(Double.parseDouble(col[11]));
                ps.setXg(Double.parseDouble(col[12]));
                ps.setXag(Double.parseDouble(col[13]));
                ps.setTeam(col[14]);

                repository.save(ps);
            }

            System.out.println("CSV imported successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
