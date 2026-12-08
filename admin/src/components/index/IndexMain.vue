<template>
	<el-main>
		<bread-crumbs :title="title" class="bread-crumbs"></bread-crumbs>
		<router-view class="router-view"></router-view>
	</el-main>
</template>
<script>
	import menu from "@/utils/menu";
	export default {
		data() {
			return {
				menuList: [],
				role: "",
				currentIndex: -2,
				itemMenu: [],
				title: ''
			};
		},
		mounted() {
			let menus = menu.list();
			this.menuList = menus;
			this.role = this.$storage.get("role");
		},
		methods: {
			menuHandler(menu) {
				this.$router.push({
					name: menu.tableName
				});
				this.title = menu.menu;
			},
			titleChange(index, menus) {
				this.currentIndex = index
				this.itemMenu = menus;
				console.log(menus);
			},
			homeChange(index) {
				this.itemMenu = [];
				this.title = ""
				this.currentIndex = index
				this.$router.push({
					name: 'home'
				});
			},
			centerChange(index) {
				this.itemMenu = [{
					"buttons": ["新增", "查看", "修改", "删除"],
					"menu": "修改密码",
					"tableName": "updatePassword"
				}, {
					"buttons": ["新增", "查看", "修改", "删除"],
					"menu": "个人信息",
					"tableName": "center"
				}];
				this.title = ""
				this.currentIndex = index
				this.$router.push({
					name: 'home'
				});
			}
		}
	};
</script>
<style lang="scss" scoped>
	a {
		text-decoration: none;
		color: #aaaaaa;
	}

	a:hover {
		background: #00aaff;
		color: #ffffff;
	}

	.nav-list {
		width: 100%;
		margin: 0 auto;
		text-align: left;
		margin-top: 20px;

		.nav-title {
			display: inline-block;
			font-size: 15px;
			color: #cccccc;
			padding: 15px 25px;
			border: none;
		}

		.nav-title.active {
			color: #00aaff;
			cursor: default;
			background-color: #1a1a2e;
		}
	}

	.nav-item {
		margin-top: 20px;
		background: #0a0a0a;
		padding: 15px 0;
		border-radius: 8px;
		border: 1px solid #1a1a2e;

		.menu {
			padding: 15px 25px;
			color: #cccccc;
		}
	}

	.el-main {
		background: linear-gradient(135deg, #0a0a0a 0%, #1a1a2e 100%);
		padding: 0 24px;
		color: #e0e0e0;
	}

	.router-view {
		padding: 20px;
		margin-top: 15px;
		background: #0d1117;
		box-sizing: border-box;
		border-radius: 12px;
		border: 1px solid #1a1a2e;
		box-shadow: 0 4px 20px rgba(0, 0, 0, 0.3);
		min-height: calc(100vh - 120px);
	}

	.bread-crumbs {
		width: 100%;
		margin-top: 10px;
		box-sizing: border-box;
		color: #cccccc;
	}
</style>