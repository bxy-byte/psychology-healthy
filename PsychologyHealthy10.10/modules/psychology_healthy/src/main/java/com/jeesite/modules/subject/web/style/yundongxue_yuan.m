clc 
clear all
t = 0;
dt=0.001;  
x=1;                                 %初值设定
y=1;
q=pi/6;
xr=0;
yr=0;
qr=0;

k1=5;                                 %控制器参数的设置
k2=5;
delta=5;
b=0.75;                                   %模型参数,两轮间距为2b
r=0.15;                                     %轮子半径


xe = cos(q)*(xr-x)+sin(q)*(yr-y);           %位置误差计算
ye = -sin(q)*(xr-x)+cos(q)*(yr-y);
qe = qr-q;
vr=1.5;                                     %参考轨迹
wr=1;
v=0;w=0;
ddt=[];
ddx=[];
ddy=[];
ddq=[];
dxr=[];
dyr=[];
dxe=[];
dye=[];
dqe=[];
ddv=[];
ddw=[];
for i=0:10/dt                                          %利用差分法求解微分方程
% wr=0.6*rand(1,1);


xe = cos(q)*(xr-x)+sin(q)*(yr-y);           %位置误差计算
ye = -sin(q)*(xr-x)+cos(q)*(yr-y);
qe = qr-q;
q1=qe+atan(vr*ye);
q2=qe-atan(vr*ye);


v = vr*cos(qe)+k1*xe-w*vr*sin(q1/2)/(1+vr*vr*ye*ye);               %移动机器人线速度和角速度控制输入量
w = wr+k2*sin(q1/2)+2*vr*ye*cos(q2/2)+vr*vr*sin(qe)/(1+vr*vr*ye*ye);


v1=(1/r)*v+(b/r)*w;                                    %移动机器人左右轮角速度控制输入量
v2=(1/r)*v-(b/r)*w;

ddt=[ddt t];
ddx=[ddx x];
ddy=[ddy y];
ddq=[ddq q];
dxr=[dxr xr];
dyr=[dyr yr];
dxe=[dxe xe];
dye=[dye ye];
dqe=[dqe qe];
ddv=[ddv v];
ddw=[ddw w];
xe_dot=(-r/2+r/(2*b)*ye)*v1+(-r/2-r/(2*b)*ye)*v2+vr*cos(qe);  %位姿误差模型
ye_dot=-xe*r/(2*b)*v1+xe*r/(2*b)*v2+vr*sin(qe);
qe_dot=-r/(2*b)*v1+r/(2*b)*v2+wr;

xe = xe+xe_dot*dt;     %误差计算
ye = ye+ye_dot*dt;
qe = qe+qe_dot*dt;

x=x+(r/2*cos(q)*v1+r/2*cos(q)*v2)*dt;        %运动学模型
y=y+(r/2*sin(q)*v1+r/2*sin(q)*v2)*dt;
q=q+(r/(2*b)*v1-r/(2*b)*v2)*dt;

xr=xr+vr*cos(qr)*dt;               %期望轨迹
yr=yr+vr*sin(qr)*dt;
qr=qr+wr*dt;

t = t+dt;
end
save shuju;
% figure(1)
%
% plot(ddt,dxe,ddt,dye,':.',ddt,dqe,'--'),xlabel('t','FontSize',13),ylabel('xe,ye,qe','FontSize',13),legend('xe','ye','qe','FontSize',13);
% set(gca,'FontSize',13);
% % figure(2)
% % plot(ddx,ddy,'--',dxr,dyr),xlabel('x','FontSize',13),ylabel('y','FontSize',13),legend('实际轨迹','参考轨迹','FontSize',13);
% % set(gca,'FontSize',13);
% % figure(3)
% % plot(ddt,ddv,ddt,ddw,'--'),xlabel('t','FontSize',13),ylabel('v,w','FontSize',13),legend('v','w','FontSize',13);
% % set(gca,'FontSize',13);
