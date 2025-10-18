$(document).ready(function() {
     // 总人数
    // $.ajax({
    //     type: "GET",
    //     url: "emotion/emotionResult/findAllPeopleCount",
    //     dataType: "json",
    //     success: function(response) {
    //         var allPeopleCount = response;
    //         $(".headcount").text(allPeopleCount);
    //     },
    //     error: function(xhr, status, error) {
    //         console.log("请求失败: " + error);
    //     }
    // });
    $.ajax({
        type: "GET",
        url: "emotion/emotionResult/findDayPeopleCount",
        dataType: "json",
        success: function(response) {
            var dayPeopleCount = response;
            $(".headcount_today").text(dayPeopleCount);
        },
        error: function(xhr, status, error) {
            console.log("请求失败: " + error);
        }
    });
    $.ajax({
        type: "GET",
        url: "emotion/emotionResult/findWeekPeopleCount",
        dataType: "json",
        success: function(response) {
            var weekPeopleCount = response;
            $(".headcount_week").text(weekPeopleCount);
        },
        error: function(xhr, status, error) {
            console.log("请求失败: " + error);
        }
    });
    // 总次数
    // $.ajax({
    //     type: "GET",
    //     url: "emotion/emotionResult/findAllMidCount",
    //     dataType: "json",
    //     success: function(response) {
    //         var allMidCount = response;
    //         $(".totalTimes").text(allMidCount);
    //     },
    //     error: function(xhr, status, error) {
    //         console.log("请求失败: " + error);
    //     }
    // });
    $.ajax({
        type: "GET",
        url: "emotion/emotionResult/findDayMidCount",
        dataType: "json",
        success: function(response) {
            var dayMidCount = response;
            $(".totalTimes_today").text(dayMidCount);
        },
        error: function(xhr, status, error) {
            console.log("请求失败: " + error);
        }
    });
    $.ajax({
        type: "GET",
        url: "emotion/emotionResult/findWeekMidCount",
        dataType: "json",
        success: function(response) {
            var weekMidCount = response;
            $(".totalTimes_week").text(weekMidCount);
        },
        error: function(xhr, status, error) {
            console.log("请求失败: " + error);
        }
    });

/*
* @Description: 大屏显示回访人数
* @param null null:
* @return: 
* @Author: 牟欣语
* @Date: 2024/4/13 17:40
*/

    // var type=2;
    // $.ajax({
    //     type: "GET",
    //     url: "subject/subjectInformation/findAnnotationByType",
    //     dataType: "json",
    //     data: { type: type }, // 传递type参数
    //     success: function(response) {
    //         var AnnotationByType = response;
    //         $(".returnVisitors").text(AnnotationByType);
    //     },
    //     error: function(xhr, status, error) {
    //         console.log("请求失败: " + error);
    //     }
    // });
    // var type=0;
    // $.ajax({
    //     type: "GET",
    //     url: "subject/subjectInformation/findAnnotationByType",
    //     dataType: "json",
    //     data: { type: type }, // 传递type参数
    //     success: function(response) {
    //         var dayAnnotationByType = response;
    //         $(".returnVisitors_today").text(dayAnnotationByType);
    //     },
    //     error: function(xhr, status, error) {
    //         console.log("请求失败: " + error);
    //     }
    // });
    // var type=1;
    // $.ajax({
    //     type: "GET",
    //     url: "subject/subjectInformation/findAnnotationByType",
    //     dataType: "json",
    //     data: { type: type }, // 传递type参数
    //     success: function(response) {
    //         var WeekAnnotationByType = response;
    //         $(".returnVisitors_week").text(WeekAnnotationByType);
    //     },
    //     error: function(xhr, status, error) {
    //         console.log("请求失败: " + error);
    //     }
    // });

    /*
    * @Description: 大屏显示建模人数
    * @param null null:
    * @return:
    * @Author: 牟欣语
    * @Date: 2024/4/13 17:40
    */
    // var type=2;
    // $.ajax({
    //     type: "GET",
    //     url: "subject/subjectInformation/findModelingByType",
    //     dataType: "json",
    //     data: { type: type }, // 传递type参数
    //     success: function(response) {
    //         var ModelingByType = response;
    //         $(".modelers").text(ModelingByType);
    //     },
    //     error: function(xhr, status, error) {
    //         console.log("请求失败: " + error);
    //     }
    // });
    // //返回一天
    // var type=0;
    // $.ajax({
    //     type: "GET",
    //     url: "subject/subjectInformation/findModelingByType",
    //     dataType: "json",
    //     data: { type: type }, // 传递type参数
    //     success: function(response) {
    //         var DayModelingByType = response;
    //         $(".modelers_today").text(DayModelingByType);
    //     },
    //     error: function(xhr, status, error) {
    //         console.log("请求失败: " + error);
    //     }
    // });
    // //返回一周
    // var type=1;
    // $.ajax({
    //     type: "GET",
    //     url: "subject/subjectInformation/findModelingByType",
    //     dataType: "json",
    //     data: { type: type }, // 传递type参数
    //     success: function(response) {
    //         var WeekModelingByType = response;
    //         $(".modelers_week").text(WeekModelingByType);
    //     },
    //     error: function(xhr, status, error) {
    //         console.log("请求失败: " + error);
    //     }
    // });

});