$(document).ready(function() {
    var timeFilter = 1;
    // 总人数
    $.ajax({
        type: "GET",
        url: "${ctx}/emotion/emotionResult/findAllPeopleCount",
        data: {time: timeFilter},
        dataType: "json",
        success: function(response) {
            var allPeopleCount = response;
            $(".headcount").text(allPeopleCount);
        },
        error: function(xhr, status, error) {
            console.log("请求失败: " + error);
        }
    });
    // 总次数
    $.ajax({
        type: "GET",
        url: "${ctx}/emotion/emotionResult/findAllMidCount",
        data: {time: timeFilter},
        dataType: "json",
        success: function(response) {
            var allMidCount = response;
            $(".totalTimes").text(allMidCount);
        },
        error: function(xhr, status, error) {
            console.log("请求失败: " + error);
        }
    });
    // 今日检测人数
    $.ajax({
        type: "GET",
        url: "${ctx}/emotion/emotionResult/findDayPeopleCount",
        dataType: "json",
        success: function(response) {
            var dayPeopleCount = response;
            $(".headcount_today").text(dayPeopleCount);
        },
        error: function(xhr, status, error) {
            console.log("请求失败: " + error);
        }
    });
    // 今日检测次数
    $.ajax({
        type: "GET",
        url: "${ctx}/emotion/emotionResult/findDayMidCount",
        dataType: "json",
        success: function(response) {
            var dayMidCount = response;
            $(".totalTimes_today").text(dayMidCount);
        },
        error: function(xhr, status, error) {
            console.log("请求失败: " + error);
        }
    });
});