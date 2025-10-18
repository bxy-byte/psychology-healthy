// 立即执行函数，防止变量污染 (function() {})();
//大屏图表 --测试次数统计
// var timeFilter = 1;
// function selectButton(button) {
//     // 移除所有按钮的 selected 类
//     const buttons = document.querySelectorAll('.button');
//     buttons.forEach(btn => btn.classList.remove('selected'));
//
//     // 为当前按钮添加 selected 类
//     button.classList.add('selected');
//     // 获取被选中按钮的文本
//     const selectedText = button.textContent; // 或者使用 button.innerText
//     if(selectedText === "近一月") {timeFilter =1};
//     if(selectedText === "近三月"){timeFilter =3};
//     if(selectedText === "近六月"){timeFilter =6};
//     if(selectedText === "近一年"){timeFilter =12};
//     console.log(selectedText); // 在控制台打印出被选中按钮的文本
// }
(function () {
// 1.实例化对象
//     console.log(window.timeFilter,'图标12');
//     var myChart1 = echarts.init(document.getElementById("main1"));
//     // 2.指定配置项和数据
//     var option = {
//         tooltip: {
//             trigger: 'item',
//             formatter: '{a} <br/>{b} : {c} ({d}%)'
//         },
//         legend: {
//             // yzz
//             type: 'scroll',   //实现滚动条
//             left: 'center',
//             top: 'bottom',
//             data: [
//                 '1次',
//                 '2次',
//                 '3次',
//                 '4次',
//                 '5次',
//                 '6次',
//                 '7次',
//                 '8次',
//             ],
//             textStyle : {
//                 color : "white",
//             },
//         },
//         series: [
//             {
//                 name: '测试次数统计',
//                 type: 'pie',
//                 radius: [30, 60],
//                 center: ['50%', '40%'],
//                 roseType: 'area',
//                 labelLine:{
//                     normal:{
//                         length:15,   	// 指示线长度
//                         lineStyle: {
//                             color: "white"  // 指示线颜色
//                         }
//                     },
//                 },
//                 itemStyle: {
//                     borderRadius: 5
//                 },
//                 data: [
//                     { value: 30, name: '1次' },
//                     { value: 28, name: '2次' },
//                     { value: 26, name: '3次' },
//                     { value: 24, name: '4次' },
//                     { value: 22, name: '5次' },
//                     { value: 20, name: '6次' },
//                     { value: 18, name: '7次' },
//                     { value: 16, name: '8次' }
//                 ]
//             }
//         ]
//     };
//     // 3.把配置项给实例对象
//     var timeFilter=12;
//     myChart1.setOption(option);
//     // yzz
//      $.ajax({
//      url: 'emotion/emotionResult/countTestNumber',
//      type: 'GET',
//     data: {time: timeFilter},
//     //  dataType: 'json',  因为获取的是map数据
//     success: function(response) {
//
//         // 获取所有的键作为legend数据
//         var legendData = Object.keys(response);
//         var seriesData = Object.entries(response).map(([name, value]) => ({name, value})); // 转换数据为ECharts所需格式
//         for (var i = 0; i < legendData.length; i++) {
//             legendData[i] += "次";
//             seriesData[i].name +="次";
//         };
//         option.series[0].data = seriesData;
//         option.legend.data = legendData;
//        myChart1.setOption(option);
//     },
//     error: function(xhr, status, error) {
//         console.log("请求失败: " + error);
//      }
//     });
//
//     // 4.让图表随屏幕自适应
//     window.addEventListener('resize', function () {
//         myChart1.resize();
//     })
})();
//大屏图表 --近12月测试统计
// (function () {
// // 1.实例化对象 近12月测试统计
//     var myChart2 = echarts.init(document.getElementById("main2"));
//     // 2.指定配置项和数据
//     var option2 = {
//         tooltip: {
//             trigger: 'axis',
//             axisPointer: {
//                 type: 'shadow'
//             }
//         },
//         legend: {
//             textStyle: {
//                 color: "white",
//             },
//             x: "right",
//             // y: "top",
//             padding: [25,0,0,0],//可设定图例[距上方距离，距右方距离，距下方距离，距左方距离]
//         },
//         grid: {
//             left: '3%',
//             right: '4%',
//             bottom: '3%',
//             containLabel: true
//         },
//         xAxis: [
//             {
//                 type: 'category',
//                 data: ['1月', '2月', '3月', '4月', '5月', '6月', '7月','8月','9月','10月','11月','12月'],
//                 axisLine: {
//                     //轴线的颜色以及宽度
//                     show: true,
//                     lineStyle: {
//                         color: "white",
//                     },
//                 },
//                 axisLabel: {
//                     //轴文字的配置
//                     show: true,
//                     textStyle: {
//                         color: "white",
//                     },
//                 },
//             }
//         ],
//         yAxis: [
//             {
//                 type: 'value',
//                 axisLine: {
//                     //轴线的颜色以及宽度
//                     show: true,
//                     lineStyle: {
//                         color: "white",
//                     },
//                 },
//                 axisLabel: {
//                     //轴文字的配置
//                     show: true,
//                     textStyle: {
//                         color: "white",
//                     },
//                 },
//             }
//         ],
//         series: [
//             {
//                 name: '测试人数',
//                 type: 'bar',
//                 // label:{
//                 //     show: true,
//                 //     position: "top",
//                 //     textStyle: {
//                 //         color: "white"
//                 //     }
//                 // },
//                 emphasis: {
//                     focus: 'series'
//                 },
//                 data: [0, 332, 301, 334, 390, 330, 320,320, 332, 301, 334, 390]
//             },
//             {
//                 name: '正常',
//                 type: 'bar',
//                 stack: 'Ad',
//                 // label:{
//                 //     show: true,
//                 //     position: "top",
//                 //     textStyle: {
//                 //         color: "white"
//                 //     }
//                 // },
//                 emphasis: {
//                     focus: 'series'
//                 },
//                 data: [120, 132, 101, 134, 90, 230, 210, 132, 101, 134, 90, 230]
//             },
//             {
//                 name: '一般',
//                 type: 'bar',
//                 stack: 'Ad',
//                 emphasis: {
//                     focus: 'series'
//                 },
//                 data: [220, 182, 191, 234, 290, 330, 310, 182, 191, 234, 290, 330]
//             },
//             {
//                 name: '关注',
//                 type: 'bar',
//                 stack: 'Ad',
//                 emphasis: {
//                     focus: 'series'
//                 },
//                 data: [150, 182, 191, 234, 290, 330, 410, 182, 191, 234, 290, 330]
//             },
//         ]
//     };
//     // 3.把配置项给实例对象
//     myChart2.setOption(option2);
// // yzz
//         $.ajax({
//         url: 'emotion/emotionResult/findTwelveTestingInformation',
//         type: 'GET',
//         dataType: 'json',
//         success: function(response) {
//             var j=11;
//             var month = [];
//             var commonlyCount = [];// 一般
//             var concernCount = [];// 关注
//             var normalCount = [];// 正常
//             var monthCount = [];// 测试人数
//             for (var i = 0; i < response.length; i++) {
//                 commonlyCount[j] = response[i].commonlyCount;
//                 concernCount[j] = response[i].concernCount;
//                 normalCount[j] = response[i].normalCount;
//                 monthCount[j] = response[i].monthCount;
//                  month[j] = response[i].month;
//                 j--;
//                  };
//                  option2.xAxis[0].data = month;
//                  option2.series[0].data = monthCount;
//                  option2.series[1].data = normalCount;
//                  option2.series[2].data = commonlyCount;
//                  option2.series[3].data = concernCount;
//            // 使用新的数据更新图表
//            myChart2.setOption(option2);
//     },
//             error: function(xhr, status, error) {
//                 console.log("请求失败: " + error);
//             }
//         });
//     // 4.让图表随屏幕自适应
//     window.addEventListener('resize', function () {
//         myChart2.resize();
//     })
// })();
//大屏图表 --部门统计
// (function () {
//     //大屏图表 --部门统计
// // 1.实例化对象
//     var myChart3 = echarts.init(document.getElementById("main3"));
//     // 2.指定配置项和数据
//     var option3 = {
//         tooltip: {
//             trigger: 'axis',
//             axisPointer: {
//                 type: 'shadow'
//             }
//         },
//         legend: {
//             textStyle: {
//                 color: "white",
//             },
//             x: "right",
//             // y: "top",
//             padding: [25,0,0,0],//可设定图例[距上方距离，距右方距离，距下方距离，距左方距离]
//         },
//         grid: {
//             left: '3%',
//             right: '4%',
//             bottom: '3%',
//             containLabel: true
//         },
//         xAxis: [
//             {
//                 type: 'category',
//                 data: ['B部门', 'C部门', 'D部门', 'E部门', 'F部门', 'G部门', 'H部门','I部门','J部门','K部门','L部门'],
//                 axisLine: {
//                     //轴线的颜色以及宽度
//                     show: true,
//                     lineStyle: {
//                         color: "white",
//                     },
//                 },
//                 axisLabel: {
//                     //轴文字的配置
//                     interval:0,
//                     show: true,
//                     textStyle: {
//                         color: "white",
//                     },
//                 },
//             }
//         ],
//         yAxis: [
//             {
//                 type: 'value',
//                 axisLine: {
//                     //轴线的颜色以及宽度
//                     show: true,
//                     lineStyle: {
//                         color: "white",
//                     },
//                 },
//                 axisLabel: {
//                     //轴文字的配置
//                     show: true,
//                     textStyle: {
//                         color: "white",
//                     },
//                 },
//             }
//         ],
//         series: [
//             {
//                 name: '测试人数',
//                 type: 'bar',
//                 emphasis: {
//                     focus: 'series'
//                 },
//                 data: [320, 332, 301, 334, 390, 330, 320,320, 332, 301, 334]
//             },
//             {
//                 name: '正常',
//                 type: 'bar',
//                 stack: 'Ad',
//                 emphasis: {
//                     focus: 'series'
//                 },
//                 data: [120, 132, 101, 134, 90, 230, 210, 132, 101, 134, 90]
//             },
//             {
//                 name: '一般',
//                 type: 'bar',
//                 stack: 'Ad',
//                 emphasis: {
//                     focus: 'series'
//                 },
//                 data: [220, 182, 191, 234, 290, 330, 310, 182, 191, 234, 290]
//             },
//             {
//                 name: '关注',
//                 type: 'bar',
//                 stack: 'Ad',
//                 emphasis: {
//                     focus: 'series'
//                 },
//                 data: [150, 182, 191, 234, 290, 330, 410, 182, 191, 234, 290]
//             },
//         ]
//     };
//     // 3.把配置项给实例对象
//     myChart3.setOption(option3);
//     // yzz
//         // 定义要传递的type参数值
//         $.ajax({
//             url: 'emotion/emotionResult/countPosition',
//             type: 'GET',
//             dataType: 'json',
//         success: function(response) {
//             // optiontt.xAxis.data =  ['1月', '2月', '3月', '4月', '5月', '6月', '7月','8月','1月','1月','1月','1月'];
//             var position = []; //部门
//             var mediumCount = [];// 一般
//             var followCount = [];// 关注
//             var normalCount = [];// 正常
//             var testNumber = [];// 测试人数
//             for (var i = 0; i < response.length; i++) {
//                 mediumCount[i] = response[i].mediumCount;
//                 followCount[i] = response[i].followCount;
//                 normalCount[i] = response[i].normalCount;
//                 testNumber[i] = response[i].testNumber;
//                 position[i] = response[i].position;
//                  };
//                  option3.xAxis[0].data = position;
//                  option3.series[0].data = testNumber;
//                  option3.series[1].data = normalCount;
//                  option3.series[2].data = mediumCount;
//                  option3.series[3].data = followCount;
//            // 使用新的数据更新图表
//            myChart3.setOption(option3);
//     },
//             error: function(xhr, status, error) {
//                 console.log("part请求失败: " + error);
//             }
//         });
//
//     // 4.让图表随屏幕自适应
//     window.addEventListener('resize', function () {
//         myChart3.resize();
//     })
// })();
//大屏图表 --性别预警--男
(function () {
    //大屏图表 --性别预警--男
    // 1.实例化对象
    var myChart7 = echarts.init(document.getElementById("main7"));
    // 2.指定配置项和数据
    var option = {
        tooltip: {
            trigger: 'item'
        },
        legend: {
            top: '4%',
            left: 'center',
            textStyle : {
                color : "white"
            }
        },
        series: [
            {
                name: '',
                type: 'pie',
                radius: ['35%', '60%'],
                center: ['50%', '60%'],//设置图位置 横纵坐标
                avoidLabelOverlap: false,
                label: {
                    show: false,
                    position: 'center'
                },
                emphasis: {
                    label: {
                        show: true,
                        fontSize: 28,
                        fontWeight: 'bold'
                    }
                },

                labelLine: {
                    show: false
                },
                data: [
                    // { value: 1048, name: '正常' },
                    // { value: 735, name: '一般' },
                    // { value: 580, name: '关注' }
                    { value: 0, name: '低' ,
                        itemStyle: {
                            color: '#c8c533',
                        },
                    },
                    { value: 0, name: '高' ,
                        itemStyle: {
                            color: '#f44336',
                        },}

                ]
            }
        ]
    };
    // 3.把配置项给实例对象
    myChart7.setOption(option);
    // mxy
    $.ajax({
        url: 'emotion/emotionResult/countNumberByGenderAndPsychology',
        type: 'GET',
        // dataType: 'json',获取的是map数据
        success: function(response) {
            // 获取第一组数据（索引为1的对象）
            var firstGroupData = response['0'];
            var gender = firstGroupData.pgender;
            // 计算总和
            var totalCount = firstGroupData.normalCount + firstGroupData.attentionCount + firstGroupData.emphasisAttentionCount;
            if(totalCount === 0){
                totalCount =1
            }
            // 计算百分比
            var normalPercentage = (firstGroupData.normalCount / totalCount * 100).toFixed(2) + '%';
            var attentionPercentage = (firstGroupData.attentionCount / totalCount * 100).toFixed(2) + '%';
            var emphasisAttentionPercentage = (firstGroupData.emphasisAttentionCount / totalCount * 100).toFixed(2) + '%';
            // 转换数据为ECharts所需格式
            var seriesData = [
                // {name: '正常', value: firstGroupData.normalCount},
                // {name: '关注', value: firstGroupData.attentionCount},
                // {name: '重点关注', value: firstGroupData.emphasisAttentionCount}
                {name: '低', value: firstGroupData.attentionCount, itemStyle: {
                        color: '#c8c533',
                    },},
                {name: '高', value: firstGroupData.emphasisAttentionCount,
                    itemStyle: {
                        color: '#f44336',
                    },}
            ];
            var percentagesArray=[attentionPercentage,emphasisAttentionPercentage]
            // 更新ECharts的配置
            option.series[0] = {
                data: seriesData,
                tooltip: {
                    trigger: 'item', // 触发类型，默认数据触发
                    formatter: function (params) {
                        // 获取当前数据点的索引
                        var index = params.dataIndex;
                        // 从 percentagesArray 中获取对应的百分比值
                        var percentage = percentagesArray[index];
                        //返回想要显示的内容
                        return gender + ' - ' + params.name + ': ' + params.value + ' (' + percentage + ')';
                    }
                }
            }
            // 设置图例数据
            // option.legend.data = ['正常', '关注', '重点关注'];
            option.legend.data = [ '低', '高'];
            myChart7.setOption(option);
        },
        error: function(xhr, status, error) {
            console.log("请求失败: " + error);
        }
    });
    // 4.让图表随屏幕自适应
    window.addEventListener('resize', function () {
        myChart7.resize();
    })
})();
//大屏图表 --性别预警--女
(function () {
    //大屏图表 --性别预警--女
// 1.实例化对象
    var myChart71 = echarts.init(document.getElementById("main71"));
    // 2.指定配置项和数据
    var option71 = {
        tooltip: {
            trigger: 'item'
        },
        legend: {
            show:true,
            top: '5%',
            left: 'center',
            textStyle : {
                color : "white"
            }
        },
        series: [
            {
                name: '',
                type: 'pie',
                radius: ['35%', '60%'],
                avoidLabelOverlap: false,
                center: ['50%', '60%'],//设置图位置 横纵坐标
                label: {
                    show: false,
                    position: 'center'
                },
                emphasis: {
                    label: {
                        show: true,
                        fontSize: 28,
                        fontWeight: 'bold',
                        // color:'white',
                    }
                },
                labelLine: {
                    show: false
                },
                data: [
                    // { value: 1048, name: '正常' },
                    // { value: 735, name: '一般' },
                    // { value: 580, name: '关注' }
                    { value: 0, name: '低' ,
                        itemStyle: {
                            color: '#c8c533',
                        },},
                    { value: 0, name: '高',
                        itemStyle: {
                            color: '#f44336',
                        },}

                ]
            }
        ]
    };
    // 3.把配置项给实例对象
    /*
    * @Description: 性别预警女
    * @return:
    * @Author: 牟欣语
    * @Date: 2024/4/16 9:41
    */
    myChart71.setOption(option71);
    $.ajax({
        url: 'emotion/emotionResult/countNumberByGenderAndPsychology',
        type: 'GET',
        // dataType: 'json',获取的是map数据
        success: function(response) {
            // 获取第二组数据（索引为1的对象）
            var secondGroupData = response['1'];
            var gender2 = secondGroupData.pgender;
            // 计算总和
            var totalCount = secondGroupData.normalCount + secondGroupData.attentionCount + secondGroupData.emphasisAttentionCount;
            if(totalCount === 0){
                totalCount =1
            }
            // 计算百分比
            var normalPercentage = (secondGroupData.normalCount / totalCount * 100).toFixed(2) + '%';
            var attentionPercentage = (secondGroupData.attentionCount / totalCount * 100).toFixed(2) + '%';
            var emphasisAttentionPercentage = (secondGroupData.emphasisAttentionCount / totalCount * 100).toFixed(2) + '%';
            // 转换数据为ECharts所需格式
            var seriesData = [
                // {name: '正常', value: secondGroupData.normalCount},
                // {name: '关注', value: secondGroupData.attentionCount},
                // {name: '重点关注', value: secondGroupData.emphasisAttentionCount}
                {name: '低', value: secondGroupData.attentionCount, itemStyle: {
                        color: '#c8c533',
                    }},
                {name: '高', value: secondGroupData.emphasisAttentionCount,
                    itemStyle: {
                        color: '#f44336',
                    }
                }
            ];
            // var percentagesArray=[normalPercentage,attentionPercentage,emphasisAttentionPercentage]
            var percentagesArray=[attentionPercentage,emphasisAttentionPercentage]
            // 更新ECharts的配置
            option71.series[0] = {
                data: seriesData,
                tooltip: {
                    trigger: 'item', // 触发类型，默认数据触发
                    formatter: function(params) {
                        // 在这里返回你想要显示的tooltip内容
                        var index=params.dataIndex;
                        var percentage=percentagesArray[index];
                        return gender2 + ' - ' + params.name + ': ' + params.value +'('+percentage+')';
                    }
                }
            }
            // 设置图例数据
            // option71.legend.data = ['正常', '关注', '重点关注'];
            option71.legend.data = [ '低', '高'];
            myChart71.setOption(option71);
        },
        error: function(xhr, status, error) {
            console.log("请求失败: " + error);
        }
    });

    // 4.让图表随屏幕自适应
    window.addEventListener('resize', function () {
        myChart71.resize();
    })
})();
//大屏图表--年龄预警
// (function () {
//     //大屏图表--年龄比例
// // 1.实例化对象
//     var myChart8 = echarts.init(document.getElementById("main8"));
//     // 2.指定配置项和数据
//     var option8 = {
//         tooltip: {
//             trigger: 'axis',
//             axisPointer: {
//                 type: 'shadow'
//             }
//         },
//         legend: {
//             textStyle : {
//                 color : "white"
//             },
//             x: "right",
//             // y: "top",
//             padding: [25,0,0,0],//可设定图例[距上方距离，距右方距离，距下方距离，距左方距离]
//         },
//         grid: {
//             left: '3%',
//             right: '4%',
//             bottom: '3%',
//             containLabel: true
//         },
//         xAxis: [
//             {
//                 type: 'category',
//                 data: ['20以下', '20-25', '25-30', '30-40', '40以上'],
//                 axisLine: {
//                     //轴线的颜色以及宽度
//                     show: true,
//                     lineStyle: {
//                         color: "white",
//                     },
//                 },
//                 axisLabel: {
//                     interval: 0,
//                     //轴文字的配置
//                     show: true,
//                     textStyle: {
//                         color: "white",
//                     },
//                 },
//             }
//         ],
//         yAxis: [
//             {
//                 type: 'value',
//                 axisLine: {
//                     //轴线的颜色以及宽度
//                     show: true,
//                     lineStyle: {
//                         color: "white",
//                     },
//                 },
//                 axisLabel: {
//                     //轴文字的配置
//                     show: true,
//                     textStyle: {
//                         color: "white",
//                     },
//                 },
//             }
//         ],
//         series: [
//
//             {
//                 name: '正常',
//                 type: 'bar',
//                 stack: 'Ad',
//                 emphasis: {
//                     focus: 'series'
//                 },
//                 data: [120, 132, 101, 134, 90]
//             },
//             {
//                 name: '关注',
//                 type: 'bar',
//                 stack: 'Ad',
//                 emphasis: {
//                     focus: 'series'
//                 },
//                 data: [220, 182, 191, 330, 310]
//             },
//             {
//                 name: '一般',
//                 type: 'bar',
//                 stack: 'Ad',
//                 emphasis: {
//                     focus: 'series'
//                 },
//                 data: [150, 232, 201, 154,  410]
//             },
//
//         ]
//     };
//     // 3.把配置项给实例对象
//     myChart8.setOption(option8);
//     /*
//     * @Description: 年龄预警
//     * @return:
//     * @Author: mxy
//     * @Date: 2024/4/13 17:44
//     */
//     $.ajax({
//         url: 'emotion/emotionResult/getPsychologyGroupByAge',
//         type: 'GET',
//         dataType: 'json',
//         success: function(response) {
//             var commonlyCount=[];//一般
//             var concernCount=[];//关注
//             var normalCount=[];//正常
//             for (var i=0;i< response.length;i++){
//                 commonlyCount[i]=response[i].commonlyCount;
//                 concernCount[i]=response[i].concernCount;
//                 normalCount[i]=response[i].normalCount;
//             };
//             option8.series[2].data=commonlyCount;
//             option8.series[1].data=concernCount;
//             option8.series[0].data=normalCount;
//
//             // 使用新的数据更新图表  
//             myChart8.setOption(option8);
//         },
//         error: function(xhr, status, error) {
//             console.log("请求失败: " + error);
//         }
//     });
//     // 4.让图表随屏幕自适应
//     window.addEventListener('resize', function () {
//         myChart8.resize();
//     })
// })();
//大屏图表 --综合指数统计--综合心理状态


// (function () {
// // 1.实例化对象
//     var myChart9 = echarts.init(document.getElementById("main9"));
//     // 2.指定配置项和数据
//     // mxy
//     var option9 = {
//         angleAxis: {
//             axisLine: {
//                 show: true,
//                 lineStyle: {
//                     color: '#00567D'
//                 }
//             },
//             axisLabel: {
//                 color: '#fff'
//             },
//             splitLine: {
//                 lineStyle: {
//                     color: '#00567D'
//                 }
//             },
//             min: 0,
//             max: 25,
//             interval: 5
//         },
//         radiusAxis: {
//             type: 'category',
//             data: ['未测试','关注','一般','正常'],
//             z: 10,
//             axisLabel: {
//                 color: '#fff'
//             }
//         },
//         polar: {
//             radius: '65%'
//         },
//         tooltip: {
//         },
//         series: [{
//             type: 'bar',
//             data: [],
//             coordinateSystem: 'polar',
//             name: 'A',
//             stack: 'a',
//             label: {
//                 show: true,
//                 position: 'middle',
//                 formatter: '{b}: {c}'
//             },
//             itemStyle: {
//                 normal: {
//                     // 定制显示（按顺序）
//                     color: function (params) {
//                         var colorList = ['#97e7ff', '#75f5ff', '#00deff', '#0093ff', '#2a5fcf']
//                         return colorList[params.dataIndex]
//                     }
//                 }
//             }
//         }]
//     };
//     // 3.把配置项给实例对象
//     myChart9.setOption(option9);
//
//     // mxy
//     $.ajax({
//         url: 'emotion/emotionResult/countNumberByPsychology',
//         type: 'GET',
//         success: function(response) {
//             var seriesData=[response.untestCount,
//                 response.concernCount,
//                 response.commonlyCount,
//                 response.normalCount,
//             ]
//             option9.series[0].data = seriesData;
//             // 使用新的数据更新图表
//             myChart9.setOption(option9);
//         },
//         error: function(xhr, status, error) {
//             console.log("请求失败: " + error);
//         }
//     });
//
//     // 4.让图表随屏幕自适应
//     window.addEventListener('resize', function () {
//         myChart9.resize();
//     })
// })();
//大屏图表 --综合指数统计--跟踪预警指数
// (function () {
// // 1.实例化对象
//     var myChart91 = echarts.init(document.getElementById("main91"));
//     // 2.指定配置项和数据
//     // mxy
//     var option91 = {
//         angleAxis: {
//             axisLine: {
//                 show: true,
//                 lineStyle: {
//                     color: '#00567D'
//                 }
//             },
//             axisLabel: {
//                 color: '#fff'
//             },
//             splitLine: {
//                 lineStyle: {
//                     color: '#00567D'
//                 }
//             },
//             min: 0,
//             max: 25,
//             interval: 5
//         },
//         radiusAxis: {
//             type: 'category',
//             data: ['低', '中', '高', '未跟踪'],
//             z: 10,
//             axisLabel: {
//                 color: '#fff'
//             }
//         },
//         polar: {
//             radius: '65%'
//         },
//         tooltip: {
//         },
//         series: [{
//             type: 'bar',
//             data: [],
//             coordinateSystem: 'polar',
//             name: 'A',
//             stack: 'a',
//             label: {
//                 show: true,
//                 position: 'middle',
//                 formatter: '{b}: {c}'
//             },
//             itemStyle: {
//                 normal: {
//                     // 定制显示（按顺序）
//                     color: function (params) {
//                         var colorList = ['#97e7ff', '#75f5ff', '#00deff', '#0093ff', '#2a5fcf']
//                         return colorList[params.dataIndex]
//                     }
//                 }
//             }
//         }]
//     };
//     // 3.把配置项给实例对象
//     myChart91.setOption(option91);
//     // mxy
//     $.ajax({
//         url: 'emotion/emotionResult/countTracking',
//         type: 'GET',
//         dataType: 'json',
//         success: function(response) {
//             var seriesData=[response.lowCount,
//                 response.mediumCount,
//                 response.highCount,
//                 response.unTrackingCount,
//             ]
//             option91.series[0].data = seriesData;
//             // 使用新的数据更新图表
//             myChart91.setOption(option91);
//         },
//         error: function(xhr, status, error) {
//             console.log("请求失败: " + error);
//         }
//     });
//     // 4.让图表随屏幕自适应
//     window.addEventListener('resize', function () {
//         myChart91.resize();
//     })
// })();
//大屏图表 --各类状态分布比例
// (function () {
//     //大屏图表 --各类状态分布比例
// // 1.实例化对象
//     var myChart4 = echarts.init(document.getElementById("main4"));
//     // 2.指定配置项和数据
//     var option4 = {
//         tooltip: {
//             trigger: 'axis',
//             axisPointer: {
//                 type: 'shadow'
//             }
//         },
//         legend: {
//             textStyle: {
//                 color: "white",
//             },
//         },
//         grid: {
//             left: '3%',
//             right: '4%',
//             bottom: '3%',
//             containLabel: true
//         },
//         xAxis: [
//             {
//                 type: 'category',
//                 data: ['疲劳', '激动', '压力', '焦虑', '平衡','能量','稳定','压抑'],
//                 axisLine: {
//                     //轴线的颜色以及宽度
//                     show: true,
//                     lineStyle: {
//                         color: "white",
//                     },
//                 },
//                 axisLabel: {
//                     //轴文字的配置
//                     show: true,
//                     textStyle: {
//                         color: "white",
//                     },
//                 },
//             }
//         ],
//         yAxis: [
//             {
//                 type: 'value',
//                 axisLine: {
//                     //轴线的颜色以及宽度
//                     show: true,
//                     lineStyle: {
//                         color: "white",
//                     },
//                 },
//                 axisLabel: {
//                     //轴文字的配置
//                     show: true,
//                     textStyle: {
//                         color: "white",
//                     },
//                 },
//             }
//         ],
//         series: [
//
//             {
//                 name: '正常',
//                 type: 'bar',
//                 stack: 'Ad',
//                 emphasis: {
//                     focus: 'series'
//                 },
//                 data: [120, 132, 101, 134, 90, 132, 101, 134]
//             },
//             {
//                 name: '关注',
//                 type: 'bar',
//                 stack: 'Ad',
//                 emphasis: {
//                     focus: 'series'
//                 },
//                 data: [220, 182, 191, 330, 310, 182, 191, 330]
//             },
//             {
//                 name: '一般',
//                 type: 'bar',
//                 stack: 'Ad',
//                 emphasis: {
//                     focus: 'series'
//                 },
//                 data: [150, 232, 201, 154,  410, 182, 191, 330]
//             },
//
//         ]
//     };
//     // 3.把配置项给实例对象
//     myChart4.setOption(option4);
//     // mxy
//     $.ajax({
//         url: 'emotion/emotionResult/findEmotionResultByEightIndicators',
//         type: 'GET',
//         dataType: 'json',
//         success: function(response) {
//             var High=[response.fatigueHighCount,
//                 response.aggressionHighCount,
//                 response.stressHighCount,
//                 response.tensionHighCount,
//                 response.charmHighCount,
//                 response.energyHighCount,
//                 response.regulationHighCount,
//                 response.depressionHighCount,
//             ];
//             var Mid=[response.fatigueMediumCount,
//                 response.aggressionMediumCount,
//                 response.stressMediumCount,
//                 response.tensionMediumCount,
//                 response.charmMediumCount,
//                 response.energyMediumCount,
//                 response.regulationMediumCount,
//                 response.depressionMediumCount,
//             ];
//             var Low=[response.fatigueLowCount ,
//                 response.aggressionLowCount,
//                 response.stressLowCount,
//                 response.tensionLowCount,
//                 response.charmLowCount,
//                 response.energyLowCount,
//                 response.regulationLowCount,
//                 response.depressionLowCount,
//             ];
//
//             option4.series[0].data = Low;
//             option4.series[1].data = Mid;
//             option4.series[2].data = High;
//             // 使用新的数据更新图表
//             myChart4.setOption(option4);
//         },
//         error: function(xhr, status, error) {
//             console.log("请求失败: " + error);
//         }
//     });
//
//
//     // 4.让图表随屏幕自适应
//     window.addEventListener('resize', function () {
//         myChart4.resize();
//     })
// })();
//大屏图表 --近15天跟踪预警统计
(function () {
// // 1.实例化对象 近15天跟踪预警统计
//     var myChart5 = echarts.init(document.getElementById("main5"));
//     // 2.指定配置项和数据
//     var option5 = {
//         tooltip: {
//             trigger: 'axis',
//             axisPointer: {
//                 type: 'cross',
//                 label: {
//                     backgroundColor: '#6a7985'
//                 }
//             }
//         },
//         legend: {
//             data: ['低', '中', '高', '未跟踪'],
//             textStyle : {
//                 color : "white"
//             },
//         },
//         grid: {
//             left: '3%',
//             right: '4%',
//             bottom: '3%',
//             containLabel: true
//         },
//         xAxis: [
//             {
//                 type: 'category',
//                 boundaryGap: false,
//                 data: ['05-01','05-02','05-03', '05-04', '05-05', '05-06', '05-07', '05-08', '05-09','05-10','05-11','05-12','05-13','05-14','05-15'],
//                 // data:[],
//                 axisLine: {
//                     //轴线的颜色以及宽度
//                     show: true,
//                     lineStyle: {
//                         color: "white",
//                     },
//                 },
//                 axisLabel: {
//                     //轴文字的配置
//                     show: true,
//                     textStyle: {
//                         color: "white",
//                     },
//                 },
//             }
//         ],
//         yAxis: [
//             {
//                 type: 'value',
//                 axisLine: {
//                     //轴线的颜色以及宽度
//                     show: true,
//                     lineStyle: {
//                         color: "white",
//                     },
//                 },
//                 axisLabel: {
//                     //轴文字的配置
//                     show: true,
//                     textStyle: {
//                         color: "white",
//                     },
//                 },
//
//             }
//         ],
//         series: [
//             {
//                 name: '低',
//                 type: 'line',
//                 stack: 'Total',
//                 areaStyle: {},
//                 emphasis: {
//                     focus: 'series'
//                 },
//                 data: [120, 132, 101, 134, 90, 230, 210,120, 132, 101, 134, 90, 230, 210,222]
//             },
//             {
//                 name: '中',
//                 type: 'line',
//                 stack: 'Total',
//                 areaStyle: {},
//                 emphasis: {
//                     focus: 'series'
//                 },
//                 data: [220, 182, 191, 234, 290, 330, 310,220, 182, 191, 234, 290, 330, 310,333]
//             },
//             {
//                 name: '高',
//                 type: 'line',
//                 stack: 'Total',
//                 areaStyle: {},
//                 emphasis: {
//                     focus: 'series'
//                 },
//                 data: [150, 232, 201, 154, 190, 330, 410,365,150, 232, 201, 154, 190, 330, 410]
//             },
//             {
//                 name: '未跟踪',
//                 type: 'line',
//                 stack: 'Total',
//                 areaStyle: {},
//                 emphasis: {
//                     focus: 'series'
//                 },
//                 data: [320, 332, 301, 334, 390, 330, 320,320, 332, 301, 334, 390, 330, 320,289]
//             },
//
//         ]
//     };
//     // 3.把配置项给实例对象
//     myChart5.setOption(option5);
// // yzz
//         // 定义要传递的type参数值
//         $.ajax({
//             url: 'emotion/emotionResult/countFifteenDaysTracking',
//         type: 'GET',
//         dataType: 'json',
//         success: function(response) {
//             var currentTime = [];
//             var j = 14;
//             var highCount = [];
//             var mediumCount = [];
//             var lowCount =[];
//             var unTrackingCount = [];
//              for (var i = 0; i < response.length; i++) {
//                 currentTime[j] = response[i].currentTime;
//                 highCount[j] = response[i].highCount;
//                 mediumCount[j] = response[i].mediumCount;
//                 lowCount[j] = response[i].lowCount;
//                 unTrackingCount[j] = response[i].unTrackingCount ;
//                  j--;
//                  };
//                  option5.xAxis[0].data = currentTime;
//                  option5.series[2].data = highCount;
//                  option5.series[1].data = mediumCount;
//                  option5.series[0].data = lowCount;
//                  option5.series[3].data = unTrackingCount;
//            // 使用新的数据更新图表
//            myChart5.setOption(option5);
//     },
//             error: function(xhr, status, error) {
//                 console.log("请求失败: " + error);
//             }
//         });
//     // 4.让图表随屏幕自适应
//     window.addEventListener('resize', function () {
//         myChart5.resize();
//     })
})();