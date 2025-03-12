```bash
$ git push 
remote: [session-2247dea0] 23516: Incorrect username or password (access token) fatal: Authentication failed for 'https://gitee.com/g23516/springboot2203.git/'
```

> 第一次提交时出现了如上报错，发现`git push` 失败的原因是 **认证失败**，但是密码是正确的，于是进一步查询原因，发现本机绑定了SSH公钥以实现免密登录，但是电脑重装了系统于是**秘钥失效**了。 

### 重新生成密钥

将C:\Users\\<用户名>\\.ssh目录下的原公钥文件删除后打开命令行

```bash
ssh-keygen -t rsa -b 4096 -C "your_email@example.com"
```

接下来会提示你选择密钥对的保存路径和输入密码。如果不需要密码，可以直接按回车键。

完成后，会生成两个文件：`id_rsa`（私钥）和`id_rsa.pub`（公钥）。

### 将公钥添加到gieee中

1. 登录 Gitee。
2. 进入 **设置** > **SSH 公钥**。
3. 确保公钥内容与本地 `~/.ssh/id_rsa.pub` 文件中的内容一致。

### 同时清除git缓存凭据

```bash
git credential-cache exit
```

### 再次推送

出现

```bash
The authenticity of host 'gitee.com (180.76.199.13)' can't be established. ED25519 key fingerprint is SHA256:+ULzij2u99B9eWYFTw1Q4ErYG/aepHLbu96PAUCoV88. This key is not known by any other names. Are you sure you want to continue connecting (yes/no/[fingerprint])?
```

这条信息是 SSH 客户端在首次连接到一个未知主机时的安全提示。它表示 SSH 客户端无法验证 `gitee.com` 的真实性，因此询问你是否信任该主机并继续连接。yes之后三次回车

### 将远程地址改为 SSH 地址

发现还是不行，原因是使用了http方式。将远程仓库地址从 HTTPS 改为 SSH 地址，确保使用 SSH 方式进行认证。虽然已经将 SSH 公钥添加到 Gitee 账户中，但 `git push` 仍然使用了 **HTTPS** 方式进行认证，而不是 **SSH** 方式。这是因为你的本地 Git 仓库配置的远程地址是 HTTPS 地址，而不是 SSH 地址。

运行以下命令将远程地址改为 SSH 地址：

```bash
git remote set-url origin git@gitee.com:g23516/springboot2203.git
```

修改后，再次检查远程地址：

```bash
git remote -v
```

输出应为：

```bash
origin  git@gitee.com:g23516/springboot2203.git (fetch) 
origin  git@gitee.com:g23516/springboot2203.git (push)
```

运行以下命令验证 SSH 连接是否成功：

```bash
ssh -T git@gitee.com
```

如果看到类似以下输出，说明 SSH 配置成功：

```bash
Hi <你的用户名>! You've successfully authenticated, but Gitee.com does not provide shell access.
```



参考：[服务器git设置默认密码是什么 • Worktile社区](https://worktile.com/kb/ask/1784861.html)