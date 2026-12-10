package com.neusoft.nepm.controller;

import com.neusoft.nepm.po.WeatherCity;
import com.neusoft.nepm.vo.ResponseData;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/weather")
@Api(tags = "全国天气数据接口")
public class WeatherController {

    private static final List<Map<String, String>> CITY_LIST = new ArrayList<>();
    private static final String[] WEATHER_CONDITIONS = {"晴", "多云", "阴", "小雨", "中雨", "晴", "多云", "晴", "多云", "晴"};
    private static final String[] WEATHER_ICONS = {"sunny", "cloudy", "overcast", "light-rain", "moderate-rain", "sunny", "cloudy", "sunny", "cloudy", "sunny"};
    private static final String[][] AQI_LEVELS = {
            {"优", "0"},
            {"良", "1"},
            {"轻度污染", "2"},
            {"中度污染", "3"}
    };

    static {
        // 全国主要城市数据
        String[][] cities = {
                {"北京", "北京市"}, {"上海", "上海市"}, {"广州", "广东省"}, {"深圳", "广东省"},
                {"成都", "四川省"}, {"杭州", "浙江省"}, {"武汉", "湖北省"}, {"南京", "江苏省"},
                {"重庆", "重庆市"}, {"西安", "陕西省"}, {"长沙", "湖南省"}, {"郑州", "河南省"},
                {"沈阳", "辽宁省"}, {"青岛", "山东省"}, {"厦门", "福建省"}, {"昆明", "云南省"},
                {"哈尔滨", "黑龙江省"}, {"天津", "天津市"}, {"大连", "辽宁省"}, {"苏州", "江苏省"},
                {"福州", "福建省"}, {"合肥", "安徽省"}, {"南昌", "江西省"}, {"贵阳", "贵州省"},
                {"南宁", "广西壮族自治区"}, {"海口", "海南省"}, {"兰州", "甘肃省"}, {"太原", "山西省"},
                {"呼和浩特", "内蒙古自治区"}, {"西宁", "青海省"}, {"银川", "宁夏回族自治区"}, {"拉萨", "西藏自治区"}
        };
        for (String[] c : cities) {
            Map<String, String> map = new HashMap<>();
            map.put("city", c[0]);
            map.put("province", c[1]);
            CITY_LIST.add(map);
        }
    }

    @GetMapping("/listAll")
    @ApiOperation(value = "获取全国主要城市实时天气数据")
    public ResponseData<List<WeatherCity>> listAllWeather() {
        List<WeatherCity> list = generateWeatherData(CITY_LIST);
        return ResponseData.success(list);
    }

    @GetMapping("/listByProvince")
    @ApiOperation(value = "按省份分组获取天气数据")
    public ResponseData<Map<String, List<WeatherCity>>> listByProvince() {
        List<WeatherCity> all = generateWeatherData(CITY_LIST);
        Map<String, List<WeatherCity>> grouped = all.stream()
                .collect(Collectors.groupingBy(WeatherCity::getProvinceName));
        return ResponseData.success(grouped);
    }

    @GetMapping("/statistics")
    @ApiOperation(value = "获取全国天气统计概览数据")
    public ResponseData<Map<String, Object>> getWeatherStatistics() {
        List<WeatherCity> all = generateWeatherData(CITY_LIST);
        Map<String, Object> stats = new LinkedHashMap<>();

        // 平均温度
        double avgTemp = all.stream().mapToInt(WeatherCity::getTemperature).average().orElse(0);
        stats.put("averageTemperature", Math.round(avgTemp * 10) / 10.0);

        // 最高/最低温度及城市
        WeatherCity hottest = all.stream().max(Comparator.comparingInt(WeatherCity::getTemperature)).orElse(null);
        WeatherCity coldest = all.stream().min(Comparator.comparingInt(WeatherCity::getTemperature)).orElse(null);
        stats.put("hottestCity", hottest != null ? hottest.getCityName() : "--");
        stats.put("hottestTemp", hottest != null ? hottest.getTemperature() : 0);
        stats.put("coldestCity", coldest != null ? coldest.getCityName() : "--");
        stats.put("coldestTemp", coldest != null ? coldest.getTemperature() : 0);

        // AQI统计
        int excellentCount = (int) all.stream().filter(w -> "优".equals(w.getAqiLevel())).count();
        int goodCount = (int) all.stream().filter(w -> "良".equals(w.getAqiLevel())).count();
        int mildCount = (int) all.stream().filter(w -> "轻度污染".equals(w.getAqiLevel())).count();
        int moderateCount = (int) all.stream().filter(w -> "中度污染".equals(w.getAqiLevel())).count();
        stats.put("aqiExcellent", excellentCount);
        stats.put("aqiGood", goodCount);
        stats.put("aqiMild", mildCount);
        stats.put("aqiModerate", moderateCount);

        // 晴/雨/多云统计
        long sunnyCount = all.stream().filter(w -> "晴".equals(w.getWeatherCondition())).count();
        long cloudyCount = all.stream().filter(w -> "多云".equals(w.getWeatherCondition()) || "阴".equals(w.getWeatherCondition())).count();
        long rainyCount = all.stream().filter(w -> w.getWeatherCondition().contains("雨")).count();
        stats.put("sunnyCount", sunnyCount);
        stats.put("cloudyCount", cloudyCount);
        stats.put("rainyCount", rainyCount);

        // 更新时间和城市总数
        stats.put("totalCities", all.size());
        stats.put("updateTime", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));

        return ResponseData.success(stats);
    }

    /**
     * 生成模拟天气数据
     */
    private List<WeatherCity> generateWeatherData(List<Map<String, String>> cities) {
        List<WeatherCity> list = new ArrayList<>();
        ThreadLocalRandom random = ThreadLocalRandom.current();
        String now = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

        for (Map<String, String> c : cities) {
            WeatherCity w = new WeatherCity();
            w.setCityName(c.get("city"));
            w.setProvinceName(c.get("province"));

            // 根据城市所在区域生成合理的温度范围
            String city = c.get("city");
            int baseTemp;
            if (Arrays.asList("海口", "广州", "深圳", "南宁", "厦门", "福州").contains(city)) {
                baseTemp = 30; // 南方城市偏高
            } else if (Arrays.asList("哈尔滨", "沈阳", "长春", "大连").contains(city)) {
                baseTemp = 24; // 东北
            } else if (Arrays.asList("拉萨", "西宁", "兰州", "贵阳", "昆明").contains(city)) {
                baseTemp = 22; // 高原/西南
            } else {
                baseTemp = 28; // 中东部
            }
            int temp = baseTemp + random.nextInt(-5, 6);
            w.setTemperature(temp);
            w.setHighTemp(temp + random.nextInt(2, 6));
            w.setLowTemp(temp - random.nextInt(3, 8));
            w.setFeelsLike(temp + random.nextInt(-2, 2));

            // 湿度：南方偏高
            boolean isSouthern = Arrays.asList("广州", "深圳", "海口", "南宁", "厦门", "福州", "上海", "杭州", "南京", "武汉", "长沙", "南昌", "成都", "重庆", "贵阳", "昆明").contains(city);
            w.setHumidity(isSouthern ? random.nextInt(55, 90) : random.nextInt(30, 65));

            w.setWindSpeed(Math.round(random.nextDouble(1.0, 6.0) * 10) / 10.0);
            w.setWindDirection(random.nextDouble() < 0.5 ? "南风" : "北风");

            int idx = random.nextInt(WEATHER_CONDITIONS.length);
            w.setWeatherCondition(WEATHER_CONDITIONS[idx]);
            w.setWeatherIcon(WEATHER_ICONS[idx]);

            // AQI：大部分城市在良~轻度污染
            int aqi = random.nextInt(30, 150);
            w.setAqi(aqi);
            if (aqi <= 50) w.setAqiLevel("优");
            else if (aqi <= 100) w.setAqiLevel("良");
            else if (aqi <= 150) w.setAqiLevel("轻度污染");
            else w.setAqiLevel("中度污染");

            w.setPm25(random.nextInt(15, 85));
            w.setPm10(random.nextInt(25, 130));
            w.setUpdateTime(now);

            list.add(w);
        }
        return list;
    }
}
