import os

def rename_java_to_py(folder_path):
    # 遍历指定文件夹中的所有文件
    for root, dirs, files in os.walk(folder_path):
        for file in files:
            # 检查文件是否以 .java 结尾
            if file.endswith('.py'):
                # 构造旧文件路径和新文件路径
                old_file_path = os.path.join(root, file)
                new_file_path = os.path.join(root, file[:-3] + '.java')

                # 重命名文件
                os.rename(old_file_path, new_file_path)
                print(f"Renamed: {old_file_path} -> {new_file_path}")


# 指定文件夹路径
folder_path = 'D:/Workspace/Python'

# 调用函数
rename_java_to_py(folder_path)