<template>
    <div class="navbar" :style="{backgroundColor:heads.headBgColor,height:heads.headHeight,boxShadow:heads.headBoxShadow,lineHeight:heads.headHeight}">
        <div class="title-menu" :style="{justifyContent:heads.headTitleStyle=='1'?'flex-start':'center'}">
            <el-image v-if="heads.headTitleImg" class="title-img" :style="{width:heads.headTitleImgWidth,height:heads.headTitleImgHeight,boxShadow:heads.headTitleImgBoxShadow,borderRadius:heads.headTitleImgBorderRadius}" :src="heads.headTitleImgUrl" fit="cover"></el-image>
            <div class="title-name" :style="{color:heads.headFontColor,fontSize:heads.headFontSize}">{{this.$project.projectName}}</div>
        </div>
        <div class="right-menu">
            <div class="user-info" :style="{color:heads.headUserInfoFontColor,fontSize:heads.headUserInfoFontSize}">{{this.$storage.get('role')}} {{this.$storage.get('adminName')}}</div>
            <div class="logout" :style="{color:heads.headLogoutFontColor,fontSize:heads.headLogoutFontSize}" @click="onIndexTap">退出到前台</div>
            <div class="logout" :style="{color:heads.headLogoutFontColor,fontSize:heads.headLogoutFontSize}" @click="onLogout">退出登录</div>
        </div>
    </div>
</template>

<script>
    export default {
        data() {
            return {
                dialogVisible: false,
                ruleForm: {},
                user: {},
                // 修改这里：黑色主题配置
                heads: {
                    "headLogoutFontHoverColor": "#00aaff",      // 悬停文字颜色（蓝色）
                    "headFontSize": "22px",
                    "headUserInfoFontColor": "#cccccc",         // 用户信息文字颜色（浅灰）
                    "headBoxShadow": "0 2px 20px rgba(0,0,0,0.5)", // 阴影
                    "headTitleImgHeight": "44px",
                    "headLogoutFontHoverBgColor": "rgba(0,170,255,0.2)", // 悬停背景（半透蓝）
                    "headFontColor": "#ffffff",                  // 标题文字颜色（白色）
                    "headTitleImg": false,
                    "headHeight": "60px",
                    "headTitleImgBorderRadius": "22px",
                    "headTitleImgUrl": "",
                    "headBgColor": "#0a0a0a",                   // 顶部栏背景色（黑色）
                    "headTitleImgBoxShadow": "0 0 0 rgba(0,0,0,0)",
                    "headLogoutFontColor": "#cccccc",           // 退出按钮文字颜色（浅灰）
                    "headUserInfoFontSize": "14px",
                    "headTitleImgWidth": "44px",
                    "headTitleStyle": "2",
                    "headLogoutFontSize": "14px"
                },
            };
        },
        created() {
            this.setHeaderStyle()
        },
        mounted() {
            let sessionTable = this.$storage.get("sessionTable")
            this.$http({
                url: sessionTable + '/session',
                method: "get"
            }).then(({
                         data
                     }) => {
                if (data && data.code === 0) {
                    this.user = data.data;
                } else {
                    let message = this.$message
                    message.error(data.msg);
                }
            });
        },
        methods: {
            onLogout() {
                let storage = this.$storage
                let router = this.$router
                storage.clear()
                router.replace({
                    name: "login"
                });
            },
            onIndexTap(){
                window.location.href = `${this.$base.indexUrl}`
            },
            setHeaderStyle() {
                this.$nextTick(()=>{
                    document.querySelectorAll('.navbar .right-menu .logout').forEach(el=>{
                        el.addEventListener("mouseenter", e => {
                            e.stopPropagation()
                            el.style.backgroundColor = this.heads.headLogoutFontHoverBgColor
                            el.style.color = this.heads.headLogoutFontHoverColor
                        })
                        el.addEventListener("mouseleave", e => {
                            e.stopPropagation()
                            el.style.backgroundColor = "transparent"
                            el.style.color = this.heads.headLogoutFontColor
                        })
                    })
                })
            },
        }
    };
</script>

<style lang="scss" scoped>
    .navbar {
        height: 60px;
        line-height: 60px;
        width: 100%;
        padding: 0 34px;
        box-sizing: border-box;
        background-color: #0a0a0a;  // 黑色背景
        position: relative;
        z-index: 111;
        border-bottom: 1px solid #1a1a2e;  // 底部边框（深色）
        box-shadow: 0 2px 10px rgba(0,0,0,0.3);  // 阴影效果
    }

    .right-menu {
        position: absolute;
        right: 34px;
        top: 0;
        height: 100%;
        display: flex;
        justify-content: flex-end;
        align-items: center;
        z-index: 111;
    }

    .user-info {
        font-size: 14px;
        color: #cccccc;  // 浅灰色
        padding: 0 12px;
        border-right: 1px solid #333;  // 分隔线
    }

    .logout {
        font-size: 14px;
        color: #cccccc;  // 浅灰色
        padding: 0 12px;
        cursor: pointer;
        transition: all 0.3s ease;
    }

    .logout:hover {
        color: #00aaff !important;  // 悬停变蓝色
        background-color: rgba(0,170,255,0.1);
    }

    .title-menu {
        display: flex;
        justify-content: flex-start;
        align-items: center;
        width: 100%;
        height: 100%;
    }

    .title-img {
        width: 44px;
        height: 44px;
        border-radius: 22px;
        box-shadow: 0 1px 6px #444;
        margin-right: 16px;
    }

    .title-name {
        font-size: 22px;
        color: #ffffff;  // 白色标题
        font-weight: 700;
        letter-spacing: 2px;
        text-shadow: 0 0 10px rgba(0,170,255,0.3);  // 蓝色发光效果
    }
</style>