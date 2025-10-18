var color = ["#09d59c", "#0184c8", "#d63234", "#e0ac0a"];

var colorJB = [
	["#09d59c", "#09d59c8c", "#09d59c40"],
	["#0184c8", "#0184c88c", "#0184c840"],
	["#d63234", "#d632348c", "#d6323440"],
	["#e0ac0a", "#e0ac0a8c", "#e0ac0a40"],
];

var symbol = "";
// Make dynamic data.
function random() {
	return +(Math.random() * (maxData - 10)).toFixed(1);
}
let grid = {
	left: "1%",
	right: "3%",
	bottom: "2%",
	top: "28%",
	containLabel: true,
};
let ystyle = {
	type: "value",
	name: "单位（人）",
	axisLine: {
		show: true,
		symbol: ["none", "none"],
		symbolOffset: 12,
		lineStyle: {
			//color: "#fff",
			color: "rgba(255,255,255,.25)",			
		},
	},
	axisTick: {
		show: false,
	},
	splitLine: {
		show: true,
		lineStyle: {
			type: "dotted",
			color: "rgba(255,255,255,.25)",			
		},
	},

	axisLabel: {
		textStyle: {
			color: "#fff",
			fontSize: 12,
		},
	},
};

let ystyle1_1 = {
	type: "value",
	name: "单位（人）",
	axisLine: {
		show: false,
	},
	axisTick: {
		show: false,
	},
	axisLabel: {
		color: "#fff",
	},
};


let ystyle_2 = {
	type: "value",
	name: "单位（次）",
	axisLine: {
		show: true,
		symbol: ["none", "none"],
		symbolOffset: 12,
		lineStyle: {
			//color: "#fff",
			color: "rgba(255,255,255,.25)",			
		},
	},
	axisTick: {
		show: false,
	},
	splitLine: {
		show: true,
		lineStyle: {
			type: "dotted",
			color: "rgba(255,255,255,.25)",			
		},
	},

	axisLabel: {
		textStyle: {
			color: "#fff",
			fontSize: 12,
		},
	},
};


let ystyle_3 = {
	type: "value",
	//name: "单位（人）",
	axisLine: {
		show: true,
		symbol: ["none", "none"],
		symbolOffset: 12,
		lineStyle: {
			//color: "#fff",
			color: "rgba(255,255,255,.25)",			
		},
	},
	axisTick: {
		show: false,
	},
	splitLine: {
		show: true,
		lineStyle: {
			type: "dotted",
			color: "rgba(255,255,255,.25)",			
		},
	},

	axisLabel: {
		textStyle: {
			color: "#fff",
			fontSize: 12,
		},
	},
};


let xstyle = {
	type: "category",
	axisLabel: {
		inside: false,
		interval: "0",
		textStyle: {
			color: "#fff",
			fontSize: 12,
		},
	},
	axisLine: {
		show: true,
		symbol: ["none", "none"],
		symbolOffset: 12,
		lineStyle: {
			//color: "#fff",
			color: "rgba(255,255,255,.25)",			
		},
	},
};

// 测试次数
function test_conts(data) {
	return {
		tooltip: {
			trigger: "item",
			formatter: "{b} : {c} ({d}%)",
		},
		/*legend: {
			// orient: 'vertical',
			// top: 'middle',
			type: "scroll",
			orient: "vertical",
			left: 30,
			top: 40,
			bottom: 20,
			left: "5%",

			data: data.xdata,
			textStyle: {
				color: "#fff",
				fontSize: 12,
			},
		},*/
		grid: {
			...grid,
			top: "10%",
		},
		color: [
			"#1f76dc",
			"#d5d017",
			"#d5b412",
			"#57a3a1",
			"#31bca2",
			"#33cf7d",
			"#15bad1",
			"#188cd6",
			"#0684d8",
			"#5c4dd4",
		],
		series: [
			{
				type: "pie",
				radius: ["70%", "50%"],
				center: ["50%", "50%"],
				//roseType: "area",
				data:[2,3,4,5,6,7,8,9,0,1],
				label: {
					show: true,
					// color: "#fff",
					formatter(param) {
						// console.log(param);
						// correct the percentage
						let name1 = param.name;
						let name2 = param.data.value;
						let name3 = param.percent;
						return "     "+name1 + "" + name2 + "人" + "占总人数" + name3 + "%   "; //\n
					},
					rich: {
						a: {
							color: "#fff",
							fontSize: 14,
						},
						b: {
							color: "#fff",
							fontSize: 12,
						},
						c: {
							color: "#fff",
							fontSize: 12,
						},
					},
				},
				emphasis: {
					itemStyle: {
						shadowBlur: 10,
						shadowOffsetX: 0,
						shadowColor: "rgba(0, 0, 0, 0.5)",
					},
				},
			},
		],
	};
}
//XXX趋势统计
function 趋势统计(data, sexx, color) {
	return {
		//标题
		title: {
			show: true, //显示策略，默认值true,可选为：true（显示） | false（隐藏）
			text: sexx, //主标题文本，'\n'指定换行
			link: "", //主标题文本超链接,默认值true
			target: null, //指定窗口打开主标题超链接，支持'self' | 'blank'，不指定等同为'blank'（新窗口）
			subtext: "", //副标题文本，'\n'指定换行
			sublink: "", //副标题文本超链接
			subtarget: null, //指定窗口打开副标题超链接，支持'self' | 'blank'，不指定等同为'blank'（新窗口）
			x: "center", //水平安放位置，默认为'left'，可选为：'center' | 'left' | 'right' | {number}（x坐标，单位px）
			y: "center", //垂直安放位置，默认为top，可选为：'top' | 'bottom' | 'center' | {number}（y坐标，单位px）
			left: "40%",
			textAlign: null, //水平对齐方式，默认根据x设置自动调整，可选为： left' | 'right' | 'center
			backgroundColor: "rgba(0,0,0,0)", //标题背景颜色，默认'rgba(0,0,0,0)'透明
			borderColor: "#ffffff", //标题边框颜色,默认'#ccc'
			borderWidth: 0, //标题边框线宽，单位px，默认为0（无边框）
			padding: 5, //标题内边距，单位px，默认各方向内边距为5，接受数组分别设定上右下左边距
			itemGap: 0, //主副标题纵向间隔，单位px，默认为10
			textStyle: {
				//主标题文本样式{"fontSize": 18,"fontWeight": "bolder","color": "#333"}
				fontFamily: "宋体",
				fontSize: 24,
				fontStyle: "normal",
				fontWeight: "normal",
				color: "#ffffff",
			},
			subtextStyle: {
				//副标题文本样式{"color": "#aaa"}
				fontFamily: "",
				fontSize: 24,
				fontStyle: "normal",
				fontWeight: "normal",
			},
			zlevel: 0, //一级层叠控制。默认0,每一个不同的zlevel将产生一个独立的canvas，相同zlevel的组件或图标将在同一个canvas上渲染。zlevel越高越靠顶层，canvas对象增多会消耗更多的内存和性能，并不建议设置过多的zlevel，大部分情况可以通过二级层叠控制z实现层叠控制。
			z: 6, //二级层叠控制，默认6,同一个canvas（相同zlevel）上z越高约靠顶层。
		},

		tooltip: {
			trigger: "item",
			formatter: "{b} : {c} ({d}%)",
		},
		legend: {
			top: "bottom",
			data: data.xdata,
			textStyle: {
				color: "#fff",
				fontSize: 12,
			},
		},
		grid: {
			...grid,
		},
		color: color,
		series: [
			{
				type: "pie",
				radius: ["20%", "35%"],
				center: ["45%", "50%"],
				selectedMode: "single",
				data: data.ydata,
				avoidLabelOverlap: false,
				label: {
					show: false,
					color: "#fff",
					formatter(param) {
						// console.log(param);
						// correct the percentage
						let name1 = param.name;
						let name2 = param.data.value;
						let name3 = param.percent;
						return name1 + " " + name2 + "\n" + "占比" + name3 + "%";
					},
					rich: {
						name1: {
							color: "#E99720",
							fontSize: 13,
						},
						name2: {
							color: "#17B179",
							fontSize: 13,
						},
						name3: {
							color: "#3388C9",
							fontSize: 13,
						},
					},
				},
				emphasis: {
					itemStyle: {
						shadowBlur: 10,
						shadowOffsetX: 0,
						shadowColor: "rgba(0, 0, 0, 0.5)",
					},
				},
			},
		],
	};
}

// 图2
function 趋势统计_3(data, text, color) {
	arrName = getArrayValue(data, "name");
	arrValue = getArrayValue(data, "value");
	sumValue = eval(arrValue.join("+"));
	objData = array2obj(data, "name");
	optionData = getData(data);

	function getArrayValue(array, key) {
		var key = key || "value";
		var res = [];
		if (array) {
			array.forEach(function (t) {
				res.push(t[key]);
			});
		}
		return res;
	}
	function array2obj(array, key) {
		var resObj = {};
		for (var i = 0; i < array.length; i++) {
			resObj[array[i][key]] = array[i];
		}
		return resObj;
	}
	function getData(data) {
		var res = {
			series: [],
			yAxis: [],
		};
		for (let i = 0; i < data.length; i++) {
			res.series.push({
				name: text,
				type: "pie",
				clockWise: false,
				hoverAnimation: false,
				radius: [75 - i * 15 + "%", 65 - i * 15 + "%"],
				center: ["50%", "60%"],
				label: {
					show: false,
				},
				itemStyle: {
					label: {
						show: false,
					},
					labelLine: {
						show: false,
					},
					borderWidth: 5,
				},
				data: [
					{
						value: data[i].value,
						name: data[i].name,
					},
					{
						value: sumValue - data[i].value,
						name: "",
						itemStyle: {
							color: "rgba(0,0,0,0)",
							borderWidth: 0,
						},
						tooltip: {
							show: false,
						},
						hoverAnimation: false,
					},
				],
			});
			res.series.push({
				name: "",
				type: "pie",
				silent: true,
				z: 1,
				clockWise: false,
				hoverAnimation: false,
				radius: [75 - i * 15 + "%", 65 - i * 15 + "%"],
				center: ["50%", "60%"],
				label: {
					show: false,
				},
				itemStyle: {
					label: {
						show: false,
					},
					labelLine: {
						show: false,
					},
					borderWidth: 5,
				},
				data: [
					{
						value: 7.5,
						itemStyle: {
							color: "rgba(255,255,255,.1)",
							borderWidth: 0,
						},
						tooltip: {
							show: false,
						},
						hoverAnimation: false,
					},
					{
						value: 2.5,
						name: "",
						itemStyle: {
							color: "rgba(0,0,0,0)",
							borderWidth: 0,
						},
						tooltip: {
							show: false,
						},
						hoverAnimation: false,
					},
				],
			});

			res.yAxis.push(data[i]);
			// res.yAxis.push(((data[i].value / sumValue) * 100).toFixed(2) + "%");
		}
		return res;
	}
	option = {
		legend: {
			show: false,
			top: "20",
			left: "center",
			data: arrName,
			itemWidth: 12,
			itemHeight: 12,

			//itemGap: 15,
			formatter: function (name) {
				return "{title|" + name + "}:{value|" + objData[name].value + "例}";
			},
			textStyle: {
				color: "rgba(255,255,255,.45)",
				rich: {
					title: {
						fontSize: 12,
						color: "rgba(255,255,255,.45)",
					},
					value: {
						fontSize: 12,
						color: "rgba(255,255,255,.85)",
					},
				},
			},
		},

		tooltip: {
			show: true,
			trigger: "item",
			formatter: "{a}<br>{b}:{c}({d}%)",
		},
		color: color,
		grid: {
			top: "44%",
			bottom: "39%",
			left: "52%",
			containLabel: false,
		},
		yAxis: [
			{
				type: "category",
				inverse: true,
				axisLine: {
					show: false,
				},
				axisTick: {
					show: false,
				},
				axisLabel: {
					interval: 0,
					inside: true,

					textStyle: {
						color: "#fff",
						fontSize: 16,
					},

					formatter: function (value, index) {
						return ` ${data[index].name} ${(
							(data[index].value / sumValue) *
							100
						).toFixed(2)} %  `;
					},

					show: false,
				},

				axisPointer: {
					label: {
						textStyle: {
							lineHeight: 40,
						},
					},
				},
				data: optionData.yAxis,
			},
		],
		xAxis: [
			{
				show: false,
			},
		],
		series: optionData.series,
	};
	return option;
	// window.addEventListener("resize", function () {
	// 	myChart.resize();
	// });
}
// 各类状态分布比例
function gtype_list_info(data) {
	let arr = [],
		type = [],
		count = [],
		legenddata = [],
		defaultData = countDefaultData(data.ydata[0].data.length);
	data.ydata.forEach((it) => {
		arr.push({
			name: it.name,
			type: "bar",
			stack: it.type,
			emphasis: {
				focus: "series",
			},
			itemStyle: {
				width: 3,
			},
			data: it.data,
		});
		legenddata.push(it.name);
		if (type.find((item) => item == it.type)) {
		} else {
			type.push(it.type);
		}
	});

	if (type.length > 0) {
		type.forEach((it) => {
			count.push({
				name: "",
				type: "bar",
				stack: it,
				barWidth: 30,
				label: {
					normal: {
						show: true,
						position: "insideBottom",
						textStyle: { color: "#fff" },
						formatter: function (params) {
							// console.log(params);
							let series = arr;
							let dataValue = 0;
							for (let i = 0; i < series.length; i++) {
								dataValue += Number(series[i].data[params.dataIndex]);
							}
							return dataValue;
						}, // 显示的总数
					},
				},
				itemStyle: {
					normal: {
						color: "rgba(128, 128, 128, 0)", // 柱状图颜色设为透明
					},
				},
				data: defaultData,
			});
		});
	}

	arr.push(...count);
	return {
		title: {
			text: "近15天各类指标分布比例",
			textStyle: {
				color: "#9afefe",
				fontSize: 18,
				fontWeight: "normal",
			},
		},
		tooltip: {
			trigger: "axis",
			axisPointer: {
				type: "shadow",
			},
			formatter: function (params) {
				// console.log(params);
				var res = `${params[0].name} <br/>`;
				for (const item of params) {
					if (item.value !== 0) {
						res += `<span style="background: ${item.color}; height:10px; width: 10px; border-radius: 50%;display: inline-block;margin-right:10px;"></span> ${item.seriesName} ：${item.value}<br/>`;
					}
				}
				return res;
			},
		},
		legend: {
			textStyle: {
				color: "#fff",
				fontSize: 12,
			},
			x: "50%",
			// top: "1%",
			y: "3%",
		},
		grid: {
			...grid,
			bottom: "2%",
		},
		xAxis: [
			{
				...xstyle,
				data: data.xdata,
			},
		],
		yAxis: [ystyle_2],
		color: ["#37d2d4", "#2e8cff", "#e6af08"],
		series: arr,
	};
}
// 年龄比例
function 年龄比例(data) {
	let arr = [],
		type = [],
		count = [],
		legenddata = [],
		defaultData = countDefaultData(data.ydata[0].data.length);
	data.ydata.forEach((it) => {
		arr.push({
			name: it.name,
			type: "bar",
			stack: it.type,
			emphasis: {
				focus: "series",
			},
			itemStyle: {
				width: 20,
			},
			data: it.data,
		});
		legenddata.push(it.name);
		if (type.find((item) => item == it.type)) {
		} else {
			type.push(it.type);
		}
	});

	if (type.length > 0) {
		type.forEach((it) => {
			count.push({
				name: "",
				type: "bar",
				stack: it,
				barWidth: 30,
				label: {
					normal: {
						show: true,
						position: "insideBottom",
						textStyle: { color: "#fff" },
						formatter: function (params) {
							// console.log(params);
							let series = arr;
							let dataValue = 0;
							for (let i = 0; i < series.length; i++) {
								dataValue += Number(series[i].data[params.dataIndex]);
							}
							return dataValue;
						}, // 显示的总数
					},
				},
				itemStyle: {
					normal: {
						color: "rgba(128, 128, 128, 0)", // 柱状图颜色设为透明
					},
				},
				data: defaultData,
			});
		});
	}

	arr.push(...count);
	return {
		title: {
			text: "近15天年龄统计",
			textStyle: {
				color: "#9afefe",
				fontSize: 18,
				fontWeight: "normal",
			},
		},

		tooltip: {
			trigger: "axis",
			axisPointer: {
				type: "shadow",
			},
			formatter: function (params) {
				// console.log(params);
				var res = `${params[0].name} <br/>`;
				for (const item of params) {
					if (item.value !== 0) {
						res += `<span style="background: ${item.color}; height:10px; width: 10px; border-radius: 50%;display: inline-block;margin-right:10px;"></span> ${item.seriesName} ：${item.value}<br/>`;
					}
				}
				return res;
			},
		},
		legend: {
			textStyle: {
				color: "#fff",
				fontSize: 12,
			},
			x: "50%",
			// top: "1%",
			y: "3%",
		},
		grid: {
			...grid,
		},
		xAxis: [
			{
				...xstyle,
				data: data.xdata,
			},
		],
		yAxis: [ystyle_2],
		color: ["#09dd9f", "#23a8a7", "#e6af08"],
		series: arr,
	};
}
// 近12月测试统计
function last_12mons_count(data) {
	let arr = [],
		type = [],
		count = [],
		legenddata = [],
		defaultData = countDefaultData(data.ydata[0].data.length),
		color15tian = ["#62c98d", "#00ff00", "#ffff00", "#ff0000"],
		color15tianJB = [];

	color15tian.forEach((it) => {
		color15tianJB.push([it, it + "8c", it + "40"]);
	});
	data.ydata.forEach((it, i) => {
		arr.push({
			name: it.name,
			type: "bar",
			stack: it.type,
			emphasis: {
				focus: "series",
			},
			itemStyle: {
				width: 20,
				color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
					{ offset: 0, color: color15tianJB[i][0] },
					{ offset: 0.5, color: color15tianJB[i][1] },
					{ offset: 1, color: color15tianJB[i][2] },
				]),
			},
			data: it.data,
		});
		legenddata.push(it.name);
		if (type.find((item) => item == it.type)) {
		} else {
			type.push(it.type);
		}
	});
	if (type.length > 0) {
		type.forEach((it) => {
			count.push({
				name: " ",
				type: "bar",
				stack: it,
				label: {
					normal: {
						show: true,
						position: "insideBottom",
						textStyle: { color: "#fff" },
						formatter: function (params) {
							// console.log(params);
							let series = arr;
							let dataValue = 0;

							for (let i = 0; i < series.length; i++) {
								if (series[i].stack == it) {
									dataValue += Number(series[i].data[params.dataIndex]);
								}
							}
							return dataValue;
						}, // 显示的总数
					},
				},
				itemStyle: {
					normal: {
						color: "rgba(128, 128, 128, 0)", // 柱状图颜色设为透明
					},
				},
				data: defaultData,
			});
		});
	}
	// console.log(count);
	arr.push(...count);
	return {
		title: {
			text: "近12月测试统计",
			textStyle: {
				color: "#9afefe",
				fontSize: 18,
				fontWeight: "normal",
			},
		},
		tooltip: {
			trigger: "axis",
			axisPointer: {
				type: "shadow",
			},
			formatter: function (params) {
				// console.log(params);
				var res = `${params[0].name} <br/>`;
				for (const item of params) {
					if (item.value !== 0) {
						res += `<span style="background: ${item.color}; height:10px; width: 10px; border-radius: 50%;display: inline-block;margin-right:10px;"></span> ${item.seriesName} ：${item.value}<br/>`;
					}
				}
				return res;
			},
		},
		legend: {
			textStyle: {
				color: "#fff",
				fontSize: 12,
			},
			top: "1%",
			right: "0%",
			data: legenddata,
		},
		grid: {
			...grid,
			top: "28%",
		},
		xAxis: [
			{
				...xstyle,
				data: data.xdata,
			},
		],
		yAxis: [ystyle_3],
		color: color15tian,
		series: arr,
	};
}
// 性别预警
function 性别预警(data, sexx) {
	let color =
		sexx == "男"
			? ["#07ebfd", "#057beb", "#4acd9c"]
			: ["#ffc653", "#f6f789", "#4acd9c"];
	return {
		//标题
		title: {
			show: true, //显示策略，默认值true,可选为：true（显示） | false（隐藏）
			text: sexx, //主标题文本，'\n'指定换行
			link: "", //主标题文本超链接,默认值true
			target: null, //指定窗口打开主标题超链接，支持'self' | 'blank'，不指定等同为'blank'（新窗口）
			subtext: "", //副标题文本，'\n'指定换行
			sublink: "", //副标题文本超链接
			subtarget: null, //指定窗口打开副标题超链接，支持'self' | 'blank'，不指定等同为'blank'（新窗口）
			x: "center", //水平安放位置，默认为'left'，可选为：'center' | 'left' | 'right' | {number}（x坐标，单位px）
			y: "50", //垂直安放位置，默认为top，可选为：'top' | 'bottom' | 'center' | {number}（y坐标，单位px）

			textAlign: null, //水平对齐方式，默认根据x设置自动调整，可选为： left' | 'right' | 'center
			backgroundColor: "rgba(0,0,0,0)", //标题背景颜色，默认'rgba(0,0,0,0)'透明
			borderColor: "#ffffff", //标题边框颜色,默认'#ccc'
			borderWidth: 0, //标题边框线宽，单位px，默认为0（无边框）
			padding: 5, //标题内边距，单位px，默认各方向内边距为5，接受数组分别设定上右下左边距
			itemGap: 0, //主副标题纵向间隔，单位px，默认为10
			textStyle: {
				//主标题文本样式{"fontSize": 18,"fontWeight": "bolder","color": "#333"}
				fontFamily: "宋体",
				fontSize: 24,
				fontStyle: "normal",
				fontWeight: "normal",
				color: "#ffffff",
			},
			subtextStyle: {
				//副标题文本样式{"color": "#aaa"}
				fontFamily: "",
				fontSize: 24,
				fontStyle: "normal",
				fontWeight: "normal",
			},
			zlevel: 0, //一级层叠控制。默认0,每一个不同的zlevel将产生一个独立的canvas，相同zlevel的组件或图标将在同一个canvas上渲染。zlevel越高越靠顶层，canvas对象增多会消耗更多的内存和性能，并不建议设置过多的zlevel，大部分情况可以通过二级层叠控制z实现层叠控制。
			z: 6, //二级层叠控制，默认6,同一个canvas（相同zlevel）上z越高约靠顶层。
		},
		tooltip: {
			trigger: "item",
			formatter: "{b} : {c} ({d}%)",
		},
		legend: {
			orient: "vertical",
			// top: 'middle',

			left: "center",
			top: "bottom",
			formatter: function (name) {
				// console.log(name, data);
				let dta = data.ydata;
				let total = 0;
				let number = 0;
				let target;
				for (let i = 0; i < dta.length; i++) {
					total += Number(dta[i].value);
					if (dta[i].name == name) {
						target = Number(dta[i].value);
						number = dta[i].value;
					}
				}
				return (
					name +
					"  " +
					number +
					"(次)" +
					"  " +
					((target / total) * 100).toFixed(2) +
					"%"
				);
			},

			textStyle: {
				color: "#fff",
				fontSize: 12,
			},
		},
		grid: {},
		color: color,
		series: [
			{
				type: "pie",
				radius: ["30%", "50%"],
				center: ["50%", "30%"],

				data: data.ydata,
				label: {
					show: false,
					color: "#fff",
					formatter(param) {
						// console.log(param);
						// correct the percentage
						let name1 = param.name;
						let name2 = param.data.value;
						let name3 = param.percent;
						return name1 + " " + name2 + "\n" + "占比" + name3 + "%";
					},
					rich: {
						name1: {
							color: "#E99720",
							fontSize: 13,
						},
						name2: {
							color: "#17B179",
							fontSize: 13,
						},
						name3: {
							color: "#3388C9",
							fontSize: 13,
						},
					},
				},
			},
		],
	};
}
// 部门
function dept_counts(data) {
	var myChart3 = echarts.init(document.getElementById("main3"));
	let arr = [],
		type = [],
		count = [],
		legenddata = [],
		color15tian = ["#62c98d", "#00ff00", "#ffff00", "#ff0000"],
		color15tianJB = [],
		defaultData = countDefaultData(data.ydata[0].data.length);

	color15tian.forEach((it) => {
		color15tianJB.push([it, it + "8c", it + "40"]);
	});
	data.ydata.forEach((it, i) => {
		arr.push({
			name: it.name,
			type: "bar",
			stack: it.type,
			emphasis: {
				focus: "series",
			},
			label: {
				position: "top",
				show: false,
				color: "#fff",
			},
			itemStyle: {
				width: 20,
				color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
					{ offset: 0, color: color15tianJB[i][0] },
					{ offset: 0.5, color: color15tianJB[i][1] },
					{ offset: 1, color: color15tianJB[i][2] },
				]),
			},
			data: it.data,
		});
		legenddata.push(it.name);
		if (type.find((item) => item == it.type)) {
		} else {
			type.push(it.type);
		}
	});
	if (type.length > 0) {
		type.forEach((it) => {
			count.push({
				name: " ",
				type: "bar",
				stack: it,
				label: {
					normal: {
						show: true,
						position: "insideBottom",
						textStyle: { color: "#fff" },
						formatter: function (params) {
							// console.log(params);
							let series = arr;
							let dataValue = 0;

							for (let i = 0; i < series.length; i++) {
								if (series[i].stack == it) {
									dataValue += Number(series[i].data[params.dataIndex]);
								}
							}
							return dataValue;
						}, // 显示的总数
					},
				},
				itemStyle: {
					normal: {
						color: "rgba(128, 128, 128, 0)", // 柱状图颜色设为透明
					},
				},
				data: defaultData,
			});
		});
	}
	arr.push(...count);
	let optionss = {
		title: {
			text: "部门统计",
			textStyle: {
				color: "#9afefe",
				fontSize: 18,
				fontWeight: "normal",
			},
		},
		tooltip: {
			trigger: "axis",
			axisPointer: {
				type: "shadow",
			},
		},
		legend: {
			textStyle: {
				color: "#fff",
				fontSize: 12,
			},
			top: "1%",
			left: "right",
		},
		grid: {
			...grid,
			top: "28%",
			// containLabel: true,
		},
		color: color15tian,
		xAxis: [
			{
				...xstyle,
				data: data.xdata,

				axisTick: {
					show: false,
				},
				axisLine: {
					show: false,
				},
				z: 10,
			},
		],
		yAxis: [ystyle_3],

		series: arr,

		dataZoom: [
			{
				xAxisIndex: 0, // 这里是从X轴的0刻度开始
				show: false, // 是否显示滑动条，不影响使用
				type: "slider", // 这个 dataZoom 组件是 slider 型 dataZoom 组件
				startValue: 0, // 从头开始。
				endValue: 5, // 一次性展示多少个。
			},
		],
	};

	myChart3.setOption(optionss);

	setInterval(function () {
		if (optionss.dataZoom[0].endValue == data.xdata.length - 1) {
			optionss.dataZoom[0].endValue = 10;
			optionss.dataZoom[0].startValue = 0;
		} else {
			optionss.dataZoom[0].endValue = optionss.dataZoom[0].endValue + 1;
			optionss.dataZoom[0].startValue = optionss.dataZoom[0].startValue + 1;
		}
		myChart3.setOption(optionss);
	}, 2000);
}
//各类型正常比例值
function g_type_zc(data) {
	let arr = [],
		type = [],
		count = [],
		legendData = [],
		defaultData = countDefaultData(data.ydata[0].data.length),
		color15tian = ["#09d59c", "#0184c8", "#d63234", "#e0ac0a"],
		color15tianJB = [];

	color15tian.forEach((it) => {
		color15tianJB.push([it, it + "8c", it + "40"]);
	});
	console.log(color15tianJB);
	data.ydata.forEach((it, i) => {
		arr.push({
			name: it.name,
			type: "line",
			stack: it.type,
			areaStyle: {},
			emphasis: {
				focus: "series",
			},
			itemStyle: {
				color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
					{ offset: 0, color: color15tianJB[i][0] },
					{ offset: 0.5, color: color15tianJB[i][1] },
					{ offset: 1, color: color15tianJB[i][2] },
				]),
			},
			data: it.data,
		});
		legendData.push(it.name);
		defaultData.push(0);
		if (type.find((item) => item == it.type)) {
		} else {
			type.push(it.type);
		}
	});
	if (type.length > 0) {
		type.forEach((it) => {
			count.push({
				name: "",
				type: "line",
				stack: it,
				label: {
					normal: {
						show: true,
						position: "insideBottom",
						textStyle: { color: "#fff" },
						formatter: function (params) {
							// console.log(params);
							let series = arr;
							let dataValue = 0;
							for (let i = 0; i < series.length; i++) {
								if (series[i].stack == it) {
									dataValue += Number(series[i].data[params.dataIndex]);
								}
								dataValue += Number(series[i].data[params.dataIndex]);
							}
							return dataValue;
						}, // 显示的总数
					},
				},
				itemStyle: {
					normal: {
						color: "rgba(128, 128, 128, 0)", // 柱状图颜色设为透明
					},
				},
				data: defaultData,
			});
		});
	}
	// console.log(count);
	arr.push(...count);
	return {
		title: {
			text: "近15天跟踪预警统计",
			textStyle: {
				color: "#9afefe",
				fontSize: 18,
				fontWeight: "normal",
			},
		},
		legend: {
			textStyle: {
				color: "#fff",
				fontSize: 12,
			},
			data: legendData,
			x: "50%",
			// top: "1%",
			y: "3%",
		},
		tooltip: {
			trigger: "axis",
			axisPointer: {
				type: "cross",
				label: {
					backgroundColor: "#6a7985",
				},
			},
			formatter: function (params) {
				// console.log(params);
				var res = `${params[0].name} <br/>`;
				for (const item of params) {
					if (item.value !== 0) {
						res += `<span style="background: ${item.color}; height:10px; width: 10px; border-radius: 50%;display: inline-block;margin-right:10px;"></span> ${item.seriesName} ：${item.value}<br/>`;
					}
				}
				return res;
			},
		},

		grid: {
			...grid,
			// top: "20%",
			bottom: "3%",
		},
		xAxis: [
			{
				...xstyle,
				type: "category",
				boundaryGap: false,
				data: data.xdata,
			},
		],
		yAxis: [ystyle],
		color: color15tian,
		series: arr,
	};
}
function main_top(el, data) {
	let option = {
		tooltip: {
			show: true,
			trigger: "item",
		},
		legend: {
			top: "center",
			right: "1%",
			left: "right",
			icon: "none",
			itemGap: 2,
			orient: "vertical",
			textStyle: {
				color: "#fff",
				fontSize: 12,
			},
			formatter: function (name) {
				// console.log(data, 'data')
				let total = 0;
				let tarValue;
				for (let i = 0; i < data.length; i++) {
					total += data[i].value;
					if (data[i].name == name) {
						tarValue = data[i].value;
					}
				}
				let v = tarValue;
				//计算出百分比
				let p = Math.round((tarValue / total) * 100) + "%";
				return `${name}/${v}`; //${p}
			},
		},
		color,
		series: [
			{
				name: "",
				type: "pie",
				radius: ["0%", "70%"],
				center: ["35%", "50%"],
				avoidLabelOverlap: false,
				silent: "ture", //图形是否不响应和触发鼠标事件，默认为 false，即响应和触发鼠标事件。
				label: {
					show: false, //即响应和触发鼠标事件。,
					color: "#fff",
					formatter(param) {
						// console.log(param);
						// correct the percentage
						let name1 = param.name;
						let name2 = param.data.value;
						let name3 = param.percent;
						return name1 + " " + name2 + "\n" + "占比" + name3 + "%";
					},
					rich: {
						name1: {
							color: "#E99720",
							fontSize: 13,
						},
						name2: {
							color: "#17B179",
							fontSize: 13,
						},
						name3: {
							color: "#3388C9",
							fontSize: 13,
						},
					},
				},
				emphasis: {
					show: false,
					label: {
						show: false,
						fontSize: 12,
						fontWeight: "bold",
					},
				},
				labelLine: {
					show: false,
				},

				data: data,
			},
		],
	};
	echarts.init(el).setOption(option);
}
// 总数默认数据
function countDefaultData(length = 0) {
	let arr = [];
	for (let index = 0; index < length; index++) {
		arr.push(0);
	}
	return arr;
}
