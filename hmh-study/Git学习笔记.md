# Git学习笔记

## 一、Git简介

Git是一种分布式版本控制系统，常用于软件开发中的代码管理。它能高效地处理从小型到大型项目的版本控制，允许多个开发者同时协作开发项目，记录文件的修改历史，方便回溯和管理不同版本。

## 二、安装与配置

### 安装

在不同操作系统上可以通过官方网站下载对应的安装包进行安装：

- **Windows**：从Git官网下载安装程序，按照提示进行安装。
- **Mac**：可以使用Homebrew（如果已安装）命令 `brew install git` 安装，也可从官网下载.dmg文件安装。
- **Linux**：在Debian或Ubuntu系统中，使用 `sudo apt-get install git`；在CentOS系统中，使用 `sudo yum install git`。

### 配置

安装完成后，需要配置个人信息，这些信息会在提交时作为作者信息记录下来：

```bash
git config --global user.name "你的名字"
git config --global user.email "你的邮箱地址"
```

查看配置信息：

```bash
git config --list
```

## 三、基本操作

### 添加文件到暂存区

```bash

git add -A
```

### 提交暂存区内容到本地仓库

```bash
git commit -a -m "本次提交的描述信息"
```

`-m` 选项用于添加简短的提交说明，清晰的提交说明有助于后续了解每次提交的目的。

## 四、分支管理

### 查看分支

```bash
# 查看本地分支
git branch

```

### 创建分支

```bash
git branch 分支名
```

例如：`git branch feature/new-feature` 创建一个名为 `feature/new-feature` 的新分支。

### 切换分支

```bash
git checkout 分支名
```

例如：`git checkout master` 切换回主分支。

### 创建并切换分支

```bash
git checkout -b 分支名
```

这是 `git branch` 和 `git checkout` 两个命令的组合，例如 `git checkout -b feature/new-feature` 会创建并切换到 `feature/new-feature` 分支。

### 合并分支

假设在 `feature/new-feature` 分支上完成了开发，要合并到 `master` 分支：

1. 先切换到目标分支（这里是 `master`）：

```bash
git checkout master
```

1. 然后执行合并操作：

```bash
git merge feature/new-feature
```

## 五、远程仓库



### 推送本地分支到远程仓库

```bash
git push 
```

### 拉取远程仓库内容到本地

例如，拉取远程 `master` 分支内容到本地 `master` 分支：

```bash
git pull 
```

### 克隆远程仓库到本地

```bash
git clone 远程仓库地址
```

例如：

```bash
git clone https://github.com/你的用户名/你的仓库名.git
```

这会在当前目录下创建一个与远程仓库同名的文件夹，并将远程仓库的所有内容克隆到本地。

## 六、解决冲突

当合并分支时，如果两个分支对同一文件的同一部分进行了不同的修改，就会产生冲突。Git会在冲突文件中标记出冲突部分，例如：

```
<<<<<<< HEAD
这是主分支的修改内容
=======
这是被合并分支的修改内容
>>>>>>> 分支名
```

解决冲突的步骤如下：

1. 打开冲突文件，手动编辑文件，保留正确的修改，删除Git的冲突标记（`<<<<<<<`, `=======`, `>>>>>>>`）。
2. 修改完成后，将文件重新添加到暂存区：

```bash
git add 冲突文件名
```

1. 继续完成合并操作：

```bash
git commit
```



通过不断实践和深入学习，可以更好地掌握Git在项目开发中的应用。