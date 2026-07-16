package br.uniceub.ads.pdm.app_copa2026.repository;

public class StadiumRepository {
    public static String getEstadiosCopa2026Json() {
        return "{\n" +
                "  \"stadiums\": [\n" +
                "    {\n" +
                "      \"id\": \"estadio10_kansas\",\n" +
                "      \"name\": \"Arrowhead Stadium\",\n" +
                "      \"city\": \"Kansas City\",\n" +
                "      \"country\": \"United States\",\n" +
                "      \"capacity\": 73000,\n" +
                "      \"yearOpened\": 1972,\n" +
                "      \"architecturalStyle\": \"Classic open-air bowl\",\n" +
                "      \"lat\": 39.0489, \"lng\": -94.4839,\n" +
                "      \"googleMapsUrl\": \"https://www.google.com/maps/search/?api=1&query=Arrowhead+Stadium\",\n" +
                "      \"historicalFacts\": [\n" +
                "        \"Guinness World Record for loudest outdoor stadium: 142.2 decibels (2014)\",\n" +
                "        \"Home of the Kansas City Chiefs (NFL) since it opened in 1972\",\n" +
                "        \"Never hosted a World Cup match before 2026\"\n" +
                "      ],\n" +
                "      \"matchesHosted\": [\n" +
                "        { \"teams\": \"Argentina vs. Algeria\", \"displayDate\": \"Jun 16, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Ecuador vs. Curaçao\", \"displayDate\": \"Jun 20, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Tunisia vs. Netherlands\", \"displayDate\": \"Jun 25, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Algeria vs. Austria\", \"displayDate\": \"Jun 27, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 3, 2026\", \"stage\": \"Round of 16\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 11, 2026\", \"stage\": \"Quarterfinal\" }\n" +
                "      ]\n" +
                "    },\n" +
                "    {\n" +
                "      \"id\": \"estadio8_dallas\",\n" +
                "      \"name\": \"AT&T Stadium\",\n" +
                "      \"city\": \"Arlington\",\n" +
                "      \"country\": \"United States\",\n" +
                "      \"capacity\": 94000,\n" +
                "      \"yearOpened\": 2009,\n" +
                "      \"architecturalStyle\": \"Retractable roof structure\",\n" +
                "      \"lat\": 32.7473, \"lng\": -97.0945,\n" +
                "      \"googleMapsUrl\": \"https://www.google.com/maps/search/?api=1&query=AT%26T+Stadium\",\n" +
                "      \"historicalFacts\": [\n" +
                "        \"Nicknamed 'Jerry\\'s World' after Cowboys owner Jerry Jones\",\n" +
                "        \"Hosts more matches than any other 2026 venue: nine in total\",\n" +
                "        \"Hosted Super Bowl XLV (2011) and the NCAA Final Four\"\n" +
                "      ],\n" +
                "      \"matchesHosted\": [\n" +
                "        { \"teams\": \"Netherlands vs. Japan\", \"displayDate\": \"Jun 14, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"England vs. Croatia\", \"displayDate\": \"Jun 17, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Argentina vs. Austria\", \"displayDate\": \"Jun 22, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Japan vs. Sweden\", \"displayDate\": \"Jun 25, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Jordan vs. Algeria\", \"displayDate\": \"Jun 27, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jun 30, 2026\", \"stage\": \"Round of 32\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 3, 2026\", \"stage\": \"Round of 32\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 6, 2026\", \"stage\": \"Round of 16\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 14, 2026\", \"stage\": \"Semifinal\" }\n" +
                "      ]\n" +
                "    },\n" +
                "    {\n" +
                "      \"id\": \"estadio7_boston\",\n" +
                "      \"name\": \"Gillette Stadium\",\n" +
                "      \"city\": \"Foxborough\",\n" +
                "      \"country\": \"United States\",\n" +
                "      \"capacity\": 65000,\n" +
                "      \"yearOpened\": 2002,\n" +
                "      \"architecturalStyle\": \"Lighthouse and bridge structure\",\n" +
                "      \"lat\": 42.0909, \"lng\": -71.2643,\n" +
                "      \"googleMapsUrl\": \"https://www.google.com/maps/search/?api=1&query=Gillette+Stadium\",\n" +
                "      \"historicalFacts\": [\n" +
                "        \"The stadium\\'s lighthouse stands 218 feet tall with observation deck\",\n" +
                "        \"Replaced Foxboro Stadium, a 1994 FIFA World Cup venue\",\n" +
                "        \"Home of the New England Patriots (NFL) and Revolution (MLS)\"\n" +
                "      ],\n" +
                "      \"matchesHosted\": [\n" +
                "        { \"teams\": \"Haiti vs. Scotland\", \"displayDate\": \"Jun 13, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Iraq vs. Norway\", \"displayDate\": \"Jun 16, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Scotland vs. Morocco\", \"displayDate\": \"Jun 19, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"England vs. Ghana\", \"displayDate\": \"Jun 23, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Norway vs. France\", \"displayDate\": \"Jun 26, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jun 29, 2026\", \"stage\": \"Round of 32\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 9, 2026\", \"stage\": \"Quarterfinal\" }\n" +
                "      ]\n" +
                "    },\n" +
                "    {\n" +
                "      \"id\": \"estadio11_miami\",\n" +
                "      \"name\": \"Hard Rock Stadium\",\n" +
                "      \"city\": \"Miami Gardens\",\n" +
                "      \"country\": \"United States\",\n" +
                "      \"capacity\": 65000,\n" +
                "      \"yearOpened\": 1987,\n" +
                "      \"architecturalStyle\": \"Four-corner canopy roof\",\n" +
                "      \"lat\": 25.9580, \"lng\": -80.2389,\n" +
                "      \"googleMapsUrl\": \"https://www.google.com/maps/search/?api=1&query=Hard+Rock+Stadium\",\n" +
                "      \"historicalFacts\": [\n" +
                "        \"Has hosted the Super Bowl six times, second only to the Superdome\",\n" +
                "        \"Hosted the 2024 Copa América final (Argentina vs. Colombia)\",\n" +
                "        \"Hosts the 2026 Third Place Match on July 18\"\n" +
                "      ],\n" +
                "      \"matchesHosted\": [\n" +
                "        { \"teams\": \"Saudi Arabia vs. Uruguay\", \"displayDate\": \"Jun 15, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Uruguay vs. Cape Verde\", \"displayDate\": \"Jun 21, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Brazil vs. Scotland\", \"displayDate\": \"Jun 24, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Colombia vs. Portugal\", \"displayDate\": \"Jun 27, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 3, 2026\", \"stage\": \"Round of 32\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 11, 2026\", \"stage\": \"Quarterfinal\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 18, 2026\", \"stage\": \"Third Place Match\" }\n" +
                "      ]\n" +
                "    },\n" +
                "    {\n" +
                "      \"id\": \"estadio14_sanfrancisco\",\n" +
                "      \"name\": \"Levi\\'s Stadium\",\n" +
                "      \"city\": \"Santa Clara\",\n" +
                "      \"country\": \"United States\",\n" +
                "      \"capacity\": 71000,\n" +
                "      \"yearOpened\": 2014,\n" +
                "      \"architecturalStyle\": \"Modern open-air design\",\n" +
                "      \"lat\": 37.4033, \"lng\": -121.9694,\n" +
                "      \"googleMapsUrl\": \"https://www.google.com/maps/search/?api=1&query=Levi%27s+Stadium\",\n" +
                "      \"historicalFacts\": [\n" +
                "        \"Hosted Super Bowl 50 (2016) and Super Bowl LX (2026)\",\n" +
                "        \"Home of the San Francisco 49ers (NFL)\",\n" +
                "        \"Built with a strong sustainability focus\"\n" +
                "      ],\n" +
                "      \"matchesHosted\": [\n" +
                "        { \"teams\": \"Qatar vs. Switzerland\", \"displayDate\": \"Jun 13, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Austria vs. Jordan\", \"displayDate\": \"Jun 16, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Turkey vs. Paraguay\", \"displayDate\": \"Jun 19, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Jordan vs. Algeria\", \"displayDate\": \"Jun 22, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Paraguay vs. Australia\", \"displayDate\": \"Jun 25, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 1, 2026\", \"stage\": \"Round of 32\" }\n" +
                "      ]\n" +
                "    },\n" +
                "    {\n" +
                "      \"id\": \"estadio13_filadelfia\",\n" +
                "      \"name\": \"Lincoln Financial Field\",\n" +
                "      \"city\": \"Philadelphia\",\n" +
                "      \"country\": \"United States\",\n" +
                "      \"capacity\": 69000,\n" +
                "      \"yearOpened\": 2003,\n" +
                "      \"architecturalStyle\": \"Open-air urban bowl\",\n" +
                "      \"lat\": 39.9008, \"lng\": -75.1675,\n" +
                "      \"googleMapsUrl\": \"https://www.google.com/maps/search/?api=1&query=Lincoln+Financial+Field\",\n" +
                "      \"historicalFacts\": [\n" +
                "        \"Known as \\'The Linc\\'; home of the Philadelphia Eagles (NFL)\",\n" +
                "        \"Round of 16 match on 250th anniversary of Declaration of Independence\",\n" +
                "        \"Part of the South Philadelphia Sports Complex\"\n" +
                "      ],\n" +
                "      \"matchesHosted\": [\n" +
                "        { \"teams\": \"Ivory Coast vs. Ecuador\", \"displayDate\": \"Jun 14, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Brazil vs. Haiti\", \"displayDate\": \"Jun 19, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"France vs. Iraq\", \"displayDate\": \"Jun 22, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Curaçao vs. Ivory Coast\", \"displayDate\": \"Jun 25, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Croatia vs. Ghana\", \"displayDate\": \"Jun 27, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 4, 2026\", \"stage\": \"Round of 16\" }\n" +
                "      ]\n" +
                "    },\n" +
                "    {\n" +
                "      \"id\": \"estadio15_seattle\",\n" +
                "      \"name\": \"Lumen Field\",\n" +
                "      \"city\": \"Seattle\",\n" +
                "      \"country\": \"United States\",\n" +
                "      \"capacity\": 69000,\n" +
                "      \"yearOpened\": 2002,\n" +
                "      \"architecturalStyle\": \"Cantilevered partial roof\",\n" +
                "      \"lat\": 47.5952, \"lng\": -122.3316,\n" +
                "      \"googleMapsUrl\": \"https://www.google.com/maps/search/?api=1&query=Lumen+Field\",\n" +
                "      \"historicalFacts\": [\n" +
                "        \"Replaced the Kingdome, which was demolished in 2000\",\n" +
                "        \"Home of the Seattle Seahawks (NFL) and Seattle Sounders (MLS)\",\n" +
                "        \"Hosted the United States\\' group match against Australia\"\n" +
                "      ],\n" +
                "      \"matchesHosted\": [\n" +
                "        { \"teams\": \"Belgium vs. Egypt\", \"displayDate\": \"Jun 15, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"United States vs. Australia\", \"displayDate\": \"Jun 19, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Bosnia-Herzegovina vs. Qatar\", \"displayDate\": \"Jun 24, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Egypt vs. Iran\", \"displayDate\": \"Jun 26, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 1, 2026\", \"stage\": \"Round of 32\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 6, 2026\", \"stage\": \"Round of 16\" }\n" +
                "      ]\n" +
                "    },\n" +
                "    {\n" +
                "      \"id\": \"estadio6_atlanta\",\n" +
                "      \"name\": \"Mercedes-Benz Stadium\",\n" +
                "      \"city\": \"Atlanta\",\n" +
                "      \"country\": \"United States\",\n" +
                "      \"capacity\": 75000,\n" +
                "      \"yearOpened\": 2017,\n" +
                "      \"architecturalStyle\": \"Retractable 'camera aperture' roof\",\n" +
                "      \"lat\": 33.7555, \"lng\": -84.4010,\n" +
                "      \"googleMapsUrl\": \"https://www.google.com/maps/search/?api=1&query=Mercedes-Benz+Stadium\",\n" +
                "      \"historicalFacts\": [\n" +
                "        \"Hosted Super Bowl LIII (2019) and scheduled for 2028\",\n" +
                "        \"Home of the Atlanta Falcons (NFL) and Atlanta United (MLS)\",\n" +
                "        \"Hosts a 2026 semifinal on July 15\"\n" +
                "      ],\n" +
                "      \"matchesHosted\": [\n" +
                "        { \"teams\": \"Spain vs. Cape Verde\", \"displayDate\": \"Jun 15, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Czech Republic vs. South Africa\", \"displayDate\": \"Jun 18, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Spain vs. Saudi Arabia\", \"displayDate\": \"Jun 21, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Morocco vs. Haiti\", \"displayDate\": \"Jun 24, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Congo vs. Uzbekistan\", \"displayDate\": \"Jun 27, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 1, 2026\", \"stage\": \"Round of 32\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 7, 2026\", \"stage\": \"Round of 16\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 15, 2026\", \"stage\": \"Semifinal\" }\n" +
                "      ]\n" +
                "    },\n" +
                "    {\n" +
                "      \"id\": \"estadio12_novayork\",\n" +
                "      \"name\": \"MetLife Stadium\",\n" +
                "      \"city\": \"East Rutherford\",\n" +
                "      \"country\": \"United States\",\n" +
                "      \"capacity\": 82500,\n" +
                "      \"yearOpened\": 2010,\n" +
                "      \"architecturalStyle\": \"Modern multipurpose bowl\",\n" +
                "      \"lat\": 40.8128, \"lng\": -74.0742,\n" +
                "      \"googleMapsUrl\": \"https://www.google.com/maps/search/?api=1&query=MetLife+Stadium\",\n" +
                "      \"historicalFacts\": [\n" +
                "        \"Hosts the 2026 WORLD CUP FINAL on July 19\",\n" +
                "        \"Replaced Giants Stadium, a venue at the 1994 FIFA World Cup\",\n" +
                "        \"Hosted the 2016 Copa América Centenario final\"\n" +
                "      ],\n" +
                "      \"matchesHosted\": [\n" +
                "        { \"teams\": \"Brazil vs. Morocco\", \"displayDate\": \"Jun 13, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"France vs. Senegal\", \"displayDate\": \"Jun 16, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Norway vs. Senegal\", \"displayDate\": \"Jun 22, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Ecuador vs. Germany\", \"displayDate\": \"Jun 25, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Panama vs. England\", \"displayDate\": \"Jun 27, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jun 30, 2026\", \"stage\": \"Round of 32\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 5, 2026\", \"stage\": \"Round of 16\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 19, 2026\", \"stage\": \"Final\" }\n" +
                "      ]\n" +
                "    },\n" +
                "    {\n" +
                "      \"id\": \"estadio9_houston\",\n" +
                "      \"name\": \"NRG Stadium\",\n" +
                "      \"city\": \"Houston\",\n" +
                "      \"country\": \"United States\",\n" +
                "      \"capacity\": 72000,\n" +
                "      \"yearOpened\": 2002,\n" +
                "      \"architecturalStyle\": \"Retractable roof structure\",\n" +
                "      \"lat\": 29.6847, \"lng\": -95.4107,\n" +
                "      \"googleMapsUrl\": \"https://www.google.com/maps/search/?api=1&query=NRG+Stadium\",\n" +
                "      \"historicalFacts\": [\n" +
                "        \"Hosted the Super Bowl in 2004 and 2017\",\n" +
                "        \"Home of the Houston Texans (NFL)\",\n" +
                "        \"Hosted the 2024 NCAA football championship game\"\n" +
                "      ],\n" +
                "      \"matchesHosted\": [\n" +
                "        { \"teams\": \"Germany vs. Curaçao\", \"displayDate\": \"Jun 14, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Portugal vs. Congo\", \"displayDate\": \"Jun 17, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Netherlands vs. Sweden\", \"displayDate\": \"Jun 20, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Portugal vs. Uzbekistan\", \"displayDate\": \"Jun 23, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Cape Verde vs. Saudi Arabia\", \"displayDate\": \"Jun 26, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jun 29, 2026\", \"stage\": \"Round of 32\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 4, 2026\", \"stage\": \"Round of 16\" }\n" +
                "      ]\n" +
                "    },\n" +
                "    {\n" +
                "      \"id\": \"estadio16_losangeles\",\n" +
                "      \"name\": \"SoFi Stadium\",\n" +
                "      \"city\": \"Inglewood\",\n" +
                "      \"country\": \"United States\",\n" +
                "      \"capacity\": 70000,\n" +
                "      \"yearOpened\": 2020,\n" +
                "      \"architecturalStyle\": \"Translucent ETFE canopy roof\",\n" +
                "      \"lat\": 33.9535, \"lng\": -118.3390,\n" +
                "      \"googleMapsUrl\": \"https://www.google.com/maps/search/?api=1&query=SoFi+Stadium\",\n" +
                "      \"historicalFacts\": [\n" +
                "        \"Cost roughly $5.5 billion — the most expensive stadium in the world\",\n" +
                "        \"Hosted Super Bowl LVI (2022)\",\n" +
                "        \"Hosted the United States\\' tournament opener against Paraguay\"\n" +
                "      ],\n" +
                "      \"matchesHosted\": [\n" +
                "        { \"teams\": \"United States vs. Paraguay\", \"displayDate\": \"Jun 12, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Iran vs. New Zealand\", \"displayDate\": \"Jun 15, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Switzerland vs. Bosnia-Herzegovina\", \"displayDate\": \"Jun 18, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Belgium vs. Iran\", \"displayDate\": \"Jun 21, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Turkey vs. United States\", \"displayDate\": \"Jun 25, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jun 28, 2026\", \"stage\": \"Round of 32\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 2, 2026\", \"stage\": \"Round of 32\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 10, 2026\", \"stage\": \"Quarterfinal\" }\n" +
                "      ]\n" +
                "    },\n" +
                "    {\n" +
                "      \"id\": \"estadio4_guadalajara\",\n" +
                "      \"name\": \"Estadio Akron\",\n" +
                "      \"city\": \"Guadalajara (Zapopan)\",\n" +
                "      \"country\": \"Mexico\",\n" +
                "      \"capacity\": 48000,\n" +
                "      \"yearOpened\": 2010,\n" +
                "      \"architecturalStyle\": \"Spherical, volcano-inspired bowl shape\",\n" +
                "      \"lat\": 20.6811, \"lng\": -103.4628,\n" +
                "      \"googleMapsUrl\": \"https://www.google.com/maps/search/?api=1&query=Estadio+Akron\",\n" +
                "      \"historicalFacts\": [\n" +
                "        \"Home of Chivas de Guadalajara\",\n" +
                "        \"Hosted the opening and closing ceremonies of the 2011 Pan American Games\",\n" +
                "        \"The only one of the 16 venues with no knockout-stage matches in 2026\"\n" +
                "      ],\n" +
                "      \"matchesHosted\": [\n" +
                "        { \"teams\": \"South Korea vs. Czech Republic\", \"displayDate\": \"Jun 11, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Mexico vs. South Korea\", \"displayDate\": \"Jun 17, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Colombia vs. Congo\", \"displayDate\": \"Jun 23, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Uruguay vs. Spain\", \"displayDate\": \"Jun 26, 2026\", \"stage\": \"Group Stage\" }\n" +
                "      ]\n" +
                "    },\n" +
                "    {\n" +
                "      \"id\": \"estadio3_cidade_del_mexico\",\n" +
                "      \"name\": \"Estadio Azteca\",\n" +
                "      \"city\": \"Mexico City\",\n" +
                "      \"country\": \"Mexico\",\n" +
                "      \"capacity\": 87523,\n" +
                "      \"yearOpened\": 1966,\n" +
                "      \"architecturalStyle\": \"Historic steep concrete bowl\",\n" +
                "      \"lat\": 19.3029, \"lng\": -99.1505,\n" +
                "      \"googleMapsUrl\": \"https://www.google.com/maps/search/?api=1&query=Estadio+Azteca\",\n" +
                "      \"historicalFacts\": [\n" +
                "        \"The only stadium in history to host matches at three World Cups (1970, 1986, 2026)\",\n" +
                "        \"Site of Pelé\\'s 1970 final and Maradona\\'s 1986 'Hand of God'\",\n" +
                "        \"Hosted the 2026 opening match: Mexico 2-0 South Africa, June 11\"\n" +
                "      ],\n" +
                "      \"matchesHosted\": [\n" +
                "        { \"teams\": \"Mexico vs. South Africa\", \"displayDate\": \"Jun 11, 2026\", \"stage\": \"Opening Match\" },\n" +
                "        { \"teams\": \"Colombia vs. Uzbekistan\", \"displayDate\": \"Jun 17, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Mexico vs. Czech Republic\", \"displayDate\": \"Jun 24, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jun 30, 2026\", \"stage\": \"Round of 32\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 6, 2026\", \"stage\": \"Round of 16\" }\n" +
                "      ]\n" +
                "    },\n" +
                "    {\n" +
                "      \"id\": \"estadio5_monterrey\",\n" +
                "      \"name\": \"Estadio BBVA\",\n" +
                "      \"city\": \"Guadalupe (Monterrey)\",\n" +
                "      \"country\": \"Mexico\",\n" +
                "      \"capacity\": 53500,\n" +
                "      \"yearOpened\": 2015,\n" +
                "      \"architecturalStyle\": \"Futuristic exterior resembling metallic gills\",\n" +
                "      \"lat\": 25.6692, \"lng\": -100.2435,\n" +
                "      \"googleMapsUrl\": \"https://www.google.com/maps/search/?api=1&query=Estadio+BBVA\",\n" +
                "      \"historicalFacts\": [\n" +
                "        \"Nicknamed 'The Steel Giant'\",\n" +
                "        \"Hosted the 1,000th match in World Cup history (Tunisia vs. Japan, June 20, 2026)\",\n" +
                "        \"Home of CF Monterrey (Liga MX)\"\n" +
                "      ],\n" +
                "      \"matchesHosted\": [\n" +
                "        { \"teams\": \"Tunisia vs. Sweden\", \"displayDate\": \"Jun 14, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Tunisia vs. Japan\", \"displayDate\": \"Jun 20, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"South Korea vs. South Africa\", \"displayDate\": \"Jun 24, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jun 29, 2026\", \"stage\": \"Round of 32\" }\n" +
                "      ]\n" +
                "    },\n" +
                "    {\n" +
                "      \"id\": \"estadio1_toronto\",\n" +
                "      \"name\": \"BMO Field\",\n" +
                "      \"city\": \"Toronto\",\n" +
                "      \"country\": \"Canada\",\n" +
                "      \"capacity\": 45000,\n" +
                "      \"yearOpened\": 2007,\n" +
                "      \"architecturalStyle\": \"Compact, soccer-specific stadium\",\n" +
                "      \"lat\": 43.6332, \"lng\": -79.4186,\n" +
                "      \"googleMapsUrl\": \"https://www.google.com/maps/search/?api=1&query=BMO+Field\",\n" +
                "      \"historicalFacts\": [\n" +
                "        \"Hosted the final of the 2007 FIFA U-20 World Cup\",\n" +
                "        \"Hosted Canada\\'s tournament opener against Bosnia-Herzegovina\",\n" +
                "        \"The smallest of the 16 venues at the 2026 World Cup\"\n" +
                "      ],\n" +
                "      \"matchesHosted\": [\n" +
                "        { \"teams\": \"Canada vs. Bosnia-Herzegovina\", \"displayDate\": \"Jun 12, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Ghana vs. Panama\", \"displayDate\": \"Jun 17, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Germany vs. Ivory Coast\", \"displayDate\": \"Jun 20, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Panama vs. Croatia\", \"displayDate\": \"Jun 23, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Senegal vs. Iraq\", \"displayDate\": \"Jun 26, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 2, 2026\", \"stage\": \"Round of 32\" }\n" +
                "      ]\n" +
                "    },\n" +
                "    {\n" +
                "      \"id\": \"estadio2_vancouver\",\n" +
                "      \"name\": \"BC Place\",\n" +
                "      \"city\": \"Vancouver\",\n" +
                "      \"country\": \"Canada\",\n" +
                "      \"capacity\": 54000,\n" +
                "      \"yearOpened\": 1983,\n" +
                "      \"architecturalStyle\": \"Retractable fabric roof\",\n" +
                "      \"lat\": 49.2767, \"lng\": -123.1120,\n" +
                "      \"googleMapsUrl\": \"https://www.google.com/maps/search/?api=1&query=BC+Place\",\n" +
                "      \"historicalFacts\": [\n" +
                "        \"Hosted the opening and closing ceremonies of the 2010 Winter Olympics\",\n" +
                "        \"Hosted the final of the 2015 FIFA Women\\'s World Cup\",\n" +
                "        \"Hosts both a Round of 32 and a Round of 16 match in 2026\"\n" +
                "      ],\n" +
                "      \"matchesHosted\": [\n" +
                "        { \"teams\": \"Australia vs. Turkey\", \"displayDate\": \"Jun 13, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Canada vs. Qatar\", \"displayDate\": \"Jun 18, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"New Zealand vs. Egypt\", \"displayDate\": \"Jun 21, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Canada vs. Switzerland\", \"displayDate\": \"Jun 24, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"Belgium vs. New Zealand\", \"displayDate\": \"Jun 26, 2026\", \"stage\": \"Group Stage\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 2, 2026\", \"stage\": \"Round of 32\" },\n" +
                "        { \"teams\": \"TBD\", \"displayDate\": \"Jul 7, 2026\", \"stage\": \"Round of 16\" }\n" +
                "      ]\n" +
                "    }\n" +
                "  ]\n" +
                "}";
    }
}
