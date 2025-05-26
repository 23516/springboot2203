```bash
# 开发前切换到组长分支更新代码
$ git checkout feat_zz_6391

# 拉新代码下来
黄敏慧@LAPTOP-78IO4DR6 MINGW64 /d/springboot2203 (feat_zz_6391)
$ git pull


# 切到自己分支
黄敏慧@LAPTOP-78IO4DR6 MINGW64 /d/springboot2203 (feat_zz_6391)
$ git checkout feat_zy_6365
Switched to branch 'feat_zy_6365'
Your branch is up to date with 'origin/feat_zy_6365'.
# 用自己分支合并组长新代码
黄敏慧@LAPTOP-78IO4DR6 MINGW64 /d/springboot2203 (feat_zy_6365)
$ git merge feat_zz_6391

# 把合并后的代码推到自己分支
黄敏慧@LAPTOP-78IO4DR6 MINGW64 /d/springboot2203 (feat_zy_6365)
$ git push
Everything up-to-date
# 一顿操作（完成今日开发）后，提交到暂存区
黄敏慧@LAPTOP-78IO4DR6 MINGW64 /d/springboot2203 (feat_zy_6365)
$ git add -A
warning: in the working copy of '.idea/inspectionProfiles/Project_Default.xml', LF will be replaced by CRLF the next time Git touches it
warning: in the working copy of '.idea/workspace.xml', LF will be replaced by CRLF the next time Git touches it
# 暂存区保存文件提交到本地仓库
黄敏慧@LAPTOP-78IO4DR6 MINGW64 /d/springboot2203 (feat_zy_6365)
$ git commit -a -m "feat:提交了第一篇学习笔记"
[feat_zy_6365 9dbe0e0] feat:提交了第一篇学习笔记
 6 files changed, 249 insertions(+)
 create mode 100644 .idea/inspectionProfiles/Project_Default.xml
 create mode 100644 .idea/modules.xml
 create mode 100644 .idea/springboot2203.iml
 create mode 100644 .idea/vcs.xml
 create mode 100644 .idea/workspace.xml
 create mode 100644 "hmh-study/Git\345\255\246\344\271\240\347\254\224\350\256\260.md"
# 本地仓库提交到远程仓库
黄敏慧@LAPTOP-78IO4DR6 MINGW64 /d/springboot2203 (feat_zy_6365)
$ git push
Enumerating objects: 12, done.
Counting objects: 100% (12/12), done.
Delta compression using up to 16 threads
Compressing objects: 100% (9/9), done.
Writing objects: 100% (11/11), 3.95 KiB | 449.00 KiB/s, done.
Total 11 (delta 1), reused 0 (delta 0), pack-reused 0 (from 0)
remote: Powered by GITEE.COM [1.1.5]
remote: Set trace flag b24ba384
To https://gitee.com/g23516/springboot2203.git
   c76ec7f..9dbe0e0  feat_zy_6365 -> feat_zy_6365
# 切到组长分支
黄敏慧@LAPTOP-78IO4DR6 MINGW64 /d/springboot2203 (feat_zy_6365)
$ git checkout feat_zz_6391

# 用组长合并自己分支
黄敏慧@LAPTOP-78IO4DR6 MINGW64 /d/springboot2203 (feat_zz_6391)
$ git merge feat_zy_6365
Updating c76ec7f..9dbe0e0
Fast-forward
 .idea/inspectionProfiles/Project_Default.xml       |  19 +++
 .idea/modules.xml                                  |   8 ++
 .idea/springboot2203.iml                           |   9 ++
 .idea/vcs.xml                                      |   6 +
 .idea/workspace.xml                                |  47 ++++++
 ...255\246\344\271\240\347\254\224\350\256\260.md" | 160 +++++++++++++++++++++
 6 files changed, 249 insertions(+)
 create mode 100644 .idea/inspectionProfiles/Project_Default.xml
 create mode 100644 .idea/modules.xml
 create mode 100644 .idea/springboot2203.iml
 create mode 100644 .idea/vcs.xml
 create mode 100644 .idea/workspace.xml
 create mode 100644 "hmh-study/Git\345\255\246\344\271\240\347\254\224\350\256\260.md"
# 把新代码推上去
黄敏慧@LAPTOP-78IO4DR6 MINGW64 /d/springboot2203 (feat_zz_6391)
$ git push
Total 0 (delta 0), reused 0 (delta 0), pack-reused 0 (from 0)
remote: Powered by GITEE.COM [1.1.5]
remote: Set trace flag 63424997
To https://gitee.com/g23516/springboot2203.git
   c76ec7f..9dbe0e0  develop -> develop

# 切回自己分支
黄敏慧@LAPTOP-78IO4DR6 MINGW64 /d/springboot2203 (feat_zz_6391)
$ git checkout feat_zy_6365
Switched to branch 'feat_zy_6365'
Your branch is up to date with 'origin/feat_zy_6365'.
```
