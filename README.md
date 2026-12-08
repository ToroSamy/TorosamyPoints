# TorosamyPoints

[![Release](https://img.shields.io/github/v/release/ToroSamy/TorosamyPoints?display_name=tag&sort=semver)](https://github.com/ToroSamy/TorosamyPoints/releases)
[![License](https://img.shields.io/github/license/ToroSamy/TorosamyPoints)](LICENSE)

一个轻量、纯整数的 Minecraft 点券（积分）经济插件。

TorosamyPoints 不依赖 Vault，也不需要任何数据库。所有玩家的点券以「玩家名 → 整数点券」的形式保存在插件目录下的 `data.yml` 中，适合作为服务器内的第二货币（如点券、礼券、活动积分）使用。

## 功能特性

- **纯整数点券**：点券数量为整数，最低不会低于 0（扣除时会校验余额）。
- **玩家数据持久化**：玩家名与点券一一对应，写入 `data.yml`，重启服务器不丢失。
- **指令操作**：支持给予、扣除、查询点券，支持 Tab 补全已有玩家名。
- **PlaceholderAPI 支持**（可选）：可在计分板、聊天、菜单等插件中显示点券余额。
- **完全可自定义提示**：所有提示文本、帮助内容都可在 `lang.yml` 中修改，支持 `&` 颜色代码。

## 环境要求

| 项目 | 要求 |
| --- | --- |
| 服务端 | Paper（`api-version: 1.13` 及以上，建议使用较新的稳定版本） |
| 前置插件 | [TorosamyCore](https://www.bitlie.net)（**必需**，缺少时插件无法启动） |
| 可选插件 | [PlaceholderAPI](https://www.spigotmc.org/resources/placeholderapi.6245/)（用于占位符变量） |

## 下载

前往 [Releases](https://github.com/ToroSamy/TorosamyPoints/releases) 下载最新版本的 `TorosamyPoints-x.y.z.jar`。
**不要**使用仓库页面上的 “Source code” 压缩包，那是源码，不是可用的插件。

## 安装

1. 将 `TorosamyCore` 与 `TorosamyPoints` 的 jar 文件放入服务端的 `plugins/` 目录。
2. （可选）安装 `PlaceholderAPI`，用于显示点券变量。
3. 启动服务器。首次启动后会生成以下文件：
   - `plugins/TorosamyPoints/lang.yml`：语言与提示配置
   - `plugins/TorosamyPoints/data.yml`：玩家点券数据
4. 修改配置后执行 `/points reload` 即可生效，无需重启服务器。

## 指令

主指令为 `/points`。

| 指令 | 说明 | 所需权限 |
| --- | --- | --- |
| `/points look` | 查看自己的点券余额 | `torosamypoints.look` |
| `/points look <玩家>` | 查看指定玩家的点券余额 | `torosamypoints.look.other` |
| `/points give <玩家> <数量>` | 给玩家增加点券 | `torosamypoints.give` |
| `/points take <玩家> <数量>` | 从玩家账户扣除点券（余额不足时不会扣除） | `torosamypoints.take` |
| `/points reload` | 重载 `lang.yml` 与玩家数据 | `torosamypoints.reload` |
| `/points help` | 查看指令帮助 | `torosamypoints.help` |

说明：

- `<数量>` 只接受整数；`give` 与 `take` 使用整数加法/减法。
- `<玩家>` 支持 Tab 补全，候选为 `data.yml` 中已有记录的玩家名；也可直接输入在线玩家名（离线玩家同样可以操作，数据会保留）。
- 操作成功时，如果目标玩家在线且不是操作者本人，目标玩家会收到一条到账/扣除提示。

## 权限

| 权限节点 | 说明 | 默认 |
| --- | --- | --- |
| `torosamypoints.look` | 查看自己的点券 | 仅 OP |
| `torosamypoints.look.other` | 查看其他玩家的点券 | 仅 OP |
| `torosamypoints.give` | 给予点券 | 仅 OP |
| `torosamypoints.take` | 扣除点券 | 仅 OP |
| `torosamypoints.reload` | 重载插件配置 | 仅 OP |
| `torosamypoints.help` | 查看帮助 | 仅 OP |

插件未在 `plugin.yml` 中声明权限，因此默认只有 OP 拥有上述权限。请使用 LuckPerms 等权限插件为管理员组分配，例如：

```
/lp group admin permission set torosamypoints.give true
/lp group admin permission set torosamypoints.take true
/lp group default permission set torosamypoints.look true
/lp group default permission set torosamypoints.help true
```

## PlaceholderAPI 变量

安装 PlaceholderAPI 后可使用以下变量（Identifier：`playerpoints`）：

| 变量 | 说明 | 示例输出 |
| --- | --- | --- |
| `%playerpoints_points%` | 玩家点券（纯数字） | `12345` |
| `%playerpoints_balance%` | 同 `points` | `12345` |
| `%playerpoints_points_formatted%` | 玩家点券（千分位） | `12,345` |
| `%playerpoints_balance_formatted%` | 同 `points_formatted` | `12,345` |
| `%playerpoints_points_for_<玩家名>%` | 指定玩家的点券 | `12345` |
| `%playerpoints_points_formatted_for_<玩家名>%` | 指定玩家的点券（千分位） | `12,345` |

示例：

```yaml
# 计分板
- "&e点券: &f%playerpoints_points_formatted%"
```

## 配置文件

### `lang.yml`

所有玩家可见的文本均在此配置，支持 `&` 颜色代码（如 `&a`、`&l`）。

```yaml
# 载入玩家数据后的控制台提示
load-userdata-message: "&b[服务器娘]&a插件 &eTorosamyPoints &a成功加载 &e%amount% &a个玩家数据喵~"

# 重载成功提示
reload-message: "&b[服务器娘]&a插件 &eTorosamyPoints &a重载成功喵~"

# 查询
lookup-points: '&b[服务器娘]&a玩家 &e%player_name%&a 当前拥有 &e%amount%&a 点券'

# 给予
economy-give: "&b[服务器娘]&a成功将 &e%amount%&a 点券添加到玩家 &e%player_name%&a 账户中。目前点券: &e%now_amount%"
economy-been-give: "&b[服务器娘]&a成功收到 &e%amount%&a 点券。您目前点券: &e%now_amount%"

# 扣除
economy-min-limit: "&b[服务器娘]&c玩家 &e%player_name% &c所能持有的点券最低为: &e0"
economy-take: "&b[服务器娘]&a成功从玩家 &e%player_name% &a账户中扣除 &e%amount% &a点券。目前点券: &e%now_amount%"
economy-been-take: "&b[服务器娘]&a管理员扣除了您 &e%amount% &a点券。目前点券: &e%now_amount%"

help:
  - '&6&lTorosamyPoints &7- 整数点券经济'
  - '&8 » &b/points give <玩家> <数量> &7- 给予点券'
  - '&8 » &b/points take <玩家> <数量> &7- 扣除点券'
  - '&8 » &b/points look [玩家] &7- 查看点券余额'
  - '&8 » &b/points reload &7- 重载配置文件'
```

可用占位符：

| 占位符 | 含义 |
| --- | --- |
| `%player_name%` | 被操作/被查询的玩家名 |
| `%amount%` | 本次操作的数量（载入提示中为已载入玩家数） |
| `%now_amount%` | 操作后玩家拥有的点券 |

### `data.yml`

玩家点券数据，格式为 `玩家名: 点券`，例如：

```yaml
Steve: 1500
Alex: 320
```

- 执行 `/points give`、`/points take` 后会立即写回该文件。
- 手动编辑 `data.yml` 后，执行 `/points reload` 重新载入即可生效。

## 常见问题

**Q：点券会不会被扣成负数？**
不会。`/points take` 会先检查余额，余额不足时拒绝操作并提示，点券最低为 0。

**Q：玩家改名字后点券还在吗？**
点券以玩家名为键保存，改名后会被视为新玩家。改名后请手动修改 `data.yml` 中的键名，或在改名后使用指令重新发放。

**Q：为什么插件没有启动？**
请确认已安装 `TorosamyCore`。TorosamyPoints 将其声明为硬前置，缺失时不会加载。

**Q：数据多久保存一次？**
每次成功执行 `give` / `take` 后都会立即保存；查询与重载不会修改数据。

## 构建

需要 JDK 25 与 Maven 3.9+。本插件继承父 POM `net.torosamy:torosamy-maven-parent`，通过 `<relativePath>../torosamy-maven-parent/pom.xml</relativePath>` 解析，因此本地要求 [torosamy-maven-parent](https://github.com/ToroSamy/torosamy-maven-parent) 与本仓库目录并列。

推荐用父 POM 仓库提供的脚本构建，行为与 CI 一致（自动使用 TorosamyCore 的最新发布版本）：

```powershell
.\..\torosamy-maven-parent\tools\build-local.ps1
```

也可以直接调用 Maven（此时使用父 POM 里声明的 Core 版本，需本地已安装对应版本）：

```bash
mvn -B -ntp package
```

产物为 `target/TorosamyPoints-<version>.jar`。版本号由 `${revision}` 决定：本地不传参数时使用 `pom.xml` 里的默认值（`1.0-SNAPSHOT`），CI 发布时会传入真实版本号，因此本地无需手动改版本：

```bash
mvn -B -ntp -Drevision=1.2.3 package   # 产物为 TorosamyPoints-1.2.3.jar
```

依赖的 `net.torosamy:TorosamyCore` 直接从源码构建：本地用上面的脚本自动处理，CI 中由工作流按 Core 的最新发布版本完成。

## 发布流程

推送到 `main` 即由 GitHub Actions 自动发布，不需要手动改版本号、打 tag，也不需要 GitHub Packages 或任何 secret：

1. 检出本仓库、[TorosamyCore](https://github.com/ToroSamy/TorosamyCore) 与 [torosamy-maven-parent](https://github.com/ToroSamy/torosamy-maven-parent)，取 Core「已发布最高 tag」与父 POM 声明版本中较新的那个。
2. 用该版本号从源码构建并安装 `TorosamyCore`。
3. `.github/scripts/next-version.sh` 计算本次要发布的版本号。
4. `mvn -Drevision=<version> package` 构建本插件。
5. 创建 `v<version>` tag 与 GitHub Release，并附带 `TorosamyPoints-<version>.jar`。

上游发版即自动跟随：Core 发布新 tag 后，本插件下次构建会自动使用该版本，本仓库不需要改任何文件。

各插件依赖的版本、`plugin.yml` 公共文本、Maven 仓库配置都集中在 [torosamy-maven-parent 的 `pom.xml`](https://github.com/ToroSamy/torosamy-maven-parent/blob/main/pom.xml)，改那一处即可对整个生态生效。

版本号规则（与提交标题是否规范无关，不规范时按 patch 处理）：

| 情况 | 版本变化 |
| --- | --- |
| 仓库还没有 `v*` tag | `1.0.0` |
| 提交中出现 `BREAKING CHANGE` 或 `type!:` | major，如 `1.2.3` → `2.0.0` |
| 提交中出现 `feat:` | minor，如 `1.2.3` → `1.3.0` |
| 其余提交（`fix:`、`chore:`、无法识别的标题等） | patch，如 `1.2.3` → `1.2.4` |
| 提交标题为 `release: 2.5.0` | 强制使用 `2.5.0` |

一次 push 只发布**最终提交**的版本：即使本地连续提交了 2.1～2.5 再一起推送，也只会发布 `2.5.0`，不会补发中间版本。若算出的版本号已被占用，会自动递增 patch 后发布。

- 单个工作流配置：`.github/workflows/release.yml`
- 版本变更记录：[Releases](https://github.com/ToroSamy/TorosamyPoints/releases)（发行说明由 GitHub 按提交自动生成）

## 开源协议

本项目使用 [GPL-3.0](LICENSE) 协议开源。
